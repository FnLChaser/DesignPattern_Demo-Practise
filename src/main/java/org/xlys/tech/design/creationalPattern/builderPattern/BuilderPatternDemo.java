package org.xlys.tech.design.creationalPattern.builderPattern;

import org.xlys.tech.design.creationalPattern.builderPattern.entity.Animal;
import org.xlys.tech.design.creationalPattern.builderPattern.entity.Direct;
import org.xlys.tech.design.creationalPattern.builderPattern.entity.House;


/**
 * {{@linkplain  <a href="https://www.runoob.com/design-pattern/builder-pattern.html">Builder Pattern</a>}}
 *
 *  <br>
 * 优点 <br>
 *      <p>分离构建过程和表示，使得构建过程更加灵活，可以构建不同的表示。</p>
 *      <p>可以更好地控制构建过程，隐藏具体构建细节。</p>
 *      <p>代码复用性高，可以在不同的构建过程中重复使用相同的建造者。</p><br>
 * 缺点<br>
 *      <p>如果产品的属性较少，建造者模式可能会导致代码冗余。</p>
 *      <p>增加了系统的类和对象数量。</p><br>
 * 使用场景<br>
 *      <p>需要生成的对象具有复杂的内部结构。</p>
 *      <p>需要生成的对象内部属性相互依赖。</p>
 * */
public class BuilderPatternDemo {

    public static void main(String[] args) {
        // case 1: simulate lombok builder
        Animal dolphin = new Animal.Builder()
                .name("Dolphin")
                .maxWeight("0.5 ton")
                .maxLifeSpan(20)
                .build();
        Animal animal = new Animal(); // property of this instance cannot be changed
        System.out.println("dolphin = " + dolphin);

        // case 2: build houses with different style by Direct
        House villaWithoutPool = Direct.constructVillaWithoutPool();
        System.out.println("villaWithoutPool = " + villaWithoutPool);
        House villa = Direct.constructVilla();
        System.out.println("villa = " + villa);
        House basicHouse = Direct.constructBasicHouse();
        System.out.println("basicHouse = " + basicHouse);


    }
}
