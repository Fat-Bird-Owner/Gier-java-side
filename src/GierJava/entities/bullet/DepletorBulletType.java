package GierJava.entities.bullet;

import mindustry.entities.bullet.*;
import mindustry.gen.*;

public class DepletorBulletType extends BasicBulletType{

    public float maxHealth = -1f;
    public boolean ignoreArmor = true;

    public DepletorBulletType(){
        super();
    }

    public DepletorBulletType(float speed, float damage){
        super(speed, damage);
    }

    @Override
    public void hitEntity(Bullet b, Hitboxc entity, float health){
        if(!(entity instanceof Healthc h)){
            super.hitEntity(b, entity, health);
            return;
        }

        float originalDamage = b.damage;
        float originalPierceArmor = pierceArmor ? 1f : 0f;

        float targetHealth = h.maxHealth();

        if(maxHealth >= 0f){
            targetHealth = Math.min(targetHealth, maxHealth);
        }

        b.damage = targetHealth * (originalDamage / 100f);
        pierceArmor = ignoreArmor;

        super.hitEntity(b, entity, health);

        b.damage = originalDamage;
        pierceArmor = originalPierceArmor > 0f;
    }
}
