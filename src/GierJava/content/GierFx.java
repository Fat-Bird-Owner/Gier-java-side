package GierJava.content;

import arc.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import mindustry.entities.*;
import mindustry.entities.abilities.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.units.UnitAssembler.*;

import GierJava.graphics.*;

import static arc.graphics.g2d.Draw.rect;
import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;
import static arc.math.Angles.*;
import static mindustry.Vars.*;

public class GierFx {
    public static final Rand rand = new Rand();
    public static final Vec2 v = new Vec2();

    public static final Effect 
  
    monolithicFlame = new Effect(50f, e -> {
      
    color(GierPal.monolithFlame1, GierPal.monolithFlame2, e.fin());

    randLenVectors(e.id, 2, 11f, (x, y) -> {
        Fill.circle(e.x + x, e.y + y, 0.2f + e.fslope() * 1.5f);
    });

    color();
}).layer(62f);

}
