##  使用线程

- 实现Runnable接口
- 实现Callable接口
- 继承Thread类

### Runnable

```java
public class MyRunnable implements Runnable {
    @Override
    public void run() {
        // ...
    }
}
```

```java
public static void main(String[] args) {
    MyRunnable instance = new MyRunnable();
    Thread thread = new Thread(instance);
    thread.start();
}
```

### Callable

```java
public class MyCallable implements Callable<Integer> {
    public Integer call() {
        return 123;
    }
}
```

```java
public static void main(String[] args) throws ExecutionException, InterruptedException {
    MyCallable mc = new MyCallable();
    FutureTask<Integer> ft = new FutureTask<>(mc);
    Thread thread = new Thread(ft);
    thread.start();
    System.out.println(ft.get());
}
```

### Thread

```java
public class MyThread extends Thread {
    public void run() {
        // ...
    }
}
```

```java
public static void main(String[] args) {
    MyThread mt = new MyThread();
    mt.start();
}
```



实现接口比继承Thread更好一点。原因如下：

- java单继承，继承了Thread就不能继承其他类，但是可以实现多个接口

- 类可能只要求可执行就行，继承整个Thread类的开销过大

  

## 互斥同步

Java 提供了两种锁机制来控制多个线程对共享资源的互斥访问，第一个是 JVM 实现的**synchronized**，而另一个是 JDK 实现的**ReentrantLock**。

### Synchronized

#### 1、同步代码块

它只作用于同一个对象，如果调用两个对象上的同步代码块，就不会进行同步。

```java
    public void func(){
        synchronized (this) {
			//....
        }
    }
```

如下：使用 ExecutorService 执行了两个线程，由于调用的是同一个对象的同步代码块，因此这两个线程会进行同步，当一个线程进入同步语句块时，另一个线程就必须等待

```java
    public static void main(String[] args) {
        TreadDemo demo = new TreadDemo();
        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.execute(demo::func1);
        executorService.execute(demo::func1);
        executorService.shutdown();
    }


    public void func1() {
        synchronized (this) {
            for (int i = 0; i < 10; i++) {
                System.out.print(i + " ");
            }
        }
    }

```

```bash
0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 
```

对于以下代码，两个线程调用了不同对象的同步代码块，因此这两个线程就不需要同步。从输出结果可以看出，两个线程交叉执行。

```java
public static void main(String[] args) {
    SynchronizedExample e1 = new SynchronizedExample();
    SynchronizedExample e2 = new SynchronizedExample();
    ExecutorService executorService = Executors.newCachedThreadPool();
    executorService.execute(() -> e1.func1());
    executorService.execute(() -> e2.func1());
}
```

```bash
0 0 1 1 2 3 4 5 6 7 8 9 2 3 4 5 6 7 8 
```

#### 2、同步一个方法

同步方法跟同步代码块一样，作用于同一个对象

```java
public synchronized void func () {
    // ...
}
```

#### 3、同步一个类

```java
public void func() {
    synchronized (SynchronizedExample.class) {
        // ...
    }
}
```

作用于整个类，也就是说两个线程调用同一个类的不同对象上的这种同步语句，也会进行同步。

```java
public class SynchronizedExample {

    public void func2() {
        synchronized (SynchronizedExample.class) {
            for (int i = 0; i < 10; i++) {
                System.out.print(i + " ");
            }
        }
    }
}
```

```java
public static void main(String[] args) {
    SynchronizedExample e1 = new SynchronizedExample();
    SynchronizedExample e2 = new SynchronizedExample();
    ExecutorService executorService = Executors.newCachedThreadPool();
    executorService.execute(() -> e1.func2());
    executorService.execute(() -> e2.func2());
}
```

```java
0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9
```

#### 4、同步一个静态方法

```java
public synchronized static void fun() {
    // ...
}
```

也是作用于整个类

### ReentrantLock

是java.util.concurrent包中的锁

### CountDownLatch

