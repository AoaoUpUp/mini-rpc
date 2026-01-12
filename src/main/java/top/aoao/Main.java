package top.aoao;

/**
 * @Author: AoAo
 * @Date: 2026/1/10
 * @Description:
 *///TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) throws Exception {
        Consumer consumer = new Consumer();
        int add = consumer.add(1, 4);
        System.out.println(add);
    }
}