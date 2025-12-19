package basics;

public class PrimitiveDataTypes {


    public static void main(String[] args) {
//        shortFun();
        stringFun();
    }

    static void shortFun() {

        short max = Short.MAX_VALUE;
        short min = Short.MIN_VALUE;

        System.out.println("short最大值：" + max);
        System.out.println("short最小值：" + min);

        int size = Short.SIZE;
        System.out.println("short的位数：" + size);

        // 位运算，short的位数是16位，最高位是符号位，且位移运算默认是int，需强转成short
        short max2 = (short) ((1 << 15) - 1);
        short min2 = (short)(1 << 15);

        System.out.println("short最大值：" + max2);
        System.out.println("short最小值：" + min2);


    }

    static void stringFun() {
        // 步骤1：常量池无"abc"，堆中创建对象，常量池存入引用s1
        String s1 = "abc";
// 步骤2：常量池已有"abc"引用，直接返回，s2和s1指向同一个对象
        String s2 = "abc";
// 结果：true（引用相同）
        System.out.println(s1 == s2);
// 结果：true（内容相同）
        System.out.println(s1.equals(s2));

        // 步骤1：new String("abc") → 堆中创建新对象s3（常量池此时已有"abc"，因为字面量"abc"先入池）
        String s3 = new String("abc");
// 步骤2：intern()检查常量池，已有"abc"引用，返回常量池的引用
        String s4 = s3.intern();
// 结果：false（s3是堆新对象，s4是常量池引用）
        System.out.println(s3 == s4);
// 结果：true（s1是常量池引用，s4也是）
        System.out.println(s1 == s4);

// 进阶示例（无字面量的情况）
        String s5 = new String("a") + new String("b"); // 堆中创建"ab"对象，常量池无"ab"
        String s6 = s5.intern(); // 常量池无"ab"，将s5的引用存入常量池，返回s5的引用
        String s7 = "ab"; // 常量池已有s5的引用，直接返回
        System.out.println(s5 == s6); // true（JDK7+）
        System.out.println(s5 == s7); // true（JDK7+）
    }
}
