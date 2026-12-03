package GierJava.content;

import GierJava.world.blocks.*;
import GierJava.content.GierItems;
import GierJava.content.GierUnitTypes;
import GierJava.content.DerelictBlocks;
import GierJava.content.GierItems;

import GierJava.world.consumers.*;
import GierJava.world.meta.*;
import GierJava.graphics.GierPal;
import GierJava.entities.bullet.*;

import mindustry.content.Fx;
import mindustry.gen.Sounds;
import arc.graphics.*;
import arc.math.*;
import arc.struct.*;
import arc.Core;
import mindustry.*;
import mindustry.entities.*;
import mindustry.entities.abilities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.entities.part.DrawPart.*;
import mindustry.content.StatusEffects;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.world.*;
import mindustry.world.consumers.*;
import mindustry.world.blocks.*;
import mindustry.world.blocks.campaign.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.blocks.heat.*;
import mindustry.world.blocks.legacy.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.logic.*;
import mindustry.world.blocks.payloads.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.sandbox.*;
import mindustry.world.blocks.storage.*;
import mindustry.world.blocks.units.*;
import mindustry.world.consumers.*;
import mindustry.world.draw.*;
import mindustry.world.meta.*;
import mindustry.content.Liquids;

import static mindustry.type.ItemStack.with;
import static mindustry.Vars.*;

public class GierBlocks {
    public static Block 

    // Environement
    gierCopperOre,
    gierGraphiteOre,
    gierDepletedThoriumOre,
    denseStone,
    erodedStone,
    denseErodedStone,
    ferricBed,
    smoothBasalt,
    ferricPillar,
    balloonTree,
    largeBalloonTree,
    massiveStoneBoulder,
    
    intel,

    // Invasive Coral
    boriumCoral,
    
    // Turret
    tension,
    momentum,
    kilton,
    siphon,
    pressure,
    pulverize,

    // Distribution
    rail,
    tungstenRail,
    overheadBelt,
    railOverflow,
    droneFacility,
    facilityDropzone,

    // Liquids
    fluidSilo,
    fluidTank,
    fluidJunction,
    electricSiphon,
    mechanicalSiphon,
    
    // Production
    hydroDrill,
    tonCrusher,
    heavyExcavator,
    precipiceGrinder,
    
    // Crafting
    sunderFurnace,
    dihydrogenShaft,
    industrialBorehole,
    industrialTrimmer,
    plastaniumCrusher,
    surgeFurnace,
    oxidizationReactor,
    thermalForge,
    fabricatorMill,

    // Defense
    copperFort,
    alloyBarracade,
    insulatedWall,
    fusionDome,
    scrapMound,
    titaniumBarracade,
    denseBarracade,

    // Power
    transitNode,
    powerGrid,
    photonPanel,
    photonCell,
    ignitionGenerator,
    electricCapacitor,
    outpost,
    wattReactor,

    // Units
    assemblyBay,
    assemblyReconstructor,
    crane,
    
    // Effect
    coreSatellite,
    coreFacility,
    crate,
    restorator,
    mendPylon,
    exportPlatform,
    launchPlatform,
    constructionProjector,

    // heat
    radialConduit,
    electricRadiator;
    
    public static void load(){

        // Environment

        gierCopperOre = new OreBlock("gier-copper-ore"){{
            variants = 4;
            itemDrop = GierItems.copper;
        }};

        gierDepletedThoriumOre = new OreBlock("depleted-thorium-ore"){{
            variants = 3;
            itemDrop = GierItems.depletedThorium;
        }};
        
        gierGraphiteOre = new OreBlock("gier-graphite-ore"){{
            variants = 3;
            itemDrop = GierItems.graphite;
        }};

        denseStone = new Floor("dense-stone"){{
            variants = 3;
        }};

        erodedStone = new Floor("eroded-stone"){{
            variants = 3;
        }};

        denseErodedStone = new Floor("dense-eroded-stone"){{
            variants = 3;
        }};
            
        smoothBasalt = new Floor("smooth-basalt"){{
            variants = 3;
        }};
        
        ferricBed = new Floor("ferric-bed"){{
            variants = 4;
        }};
        
        ferricPillar = new Wall("ferric-pillar"){{
            buildVisibility = BuildVisibility.sandboxOnly;
            health = 1000; 
            requirements(Category.defense, with(GierItems.sand, 200, GierItems.graphite,50));
        }};

        balloonTree = new TallBlock("balloon-tree");
        
        largeBalloonTree = new TallBlock("large-balloon-tree");

        massiveStoneBoulder = new TallBlock("massive-stone-boulder"){{
            rotationRand = 75f;
            shadowAlpha = 0.6f;
            shadowOffset = -1.5f;
            fillsTile = false;
            layer = 81f;
            shadowLayer = 71f;
        }};

        intel = new WorldMessageBlock("intel"){{
            requirements(Category.logic, BuildVisibility.worldProcessorOnly, with());

            size = 1;
            maxTextLength = 400;

            panelWidth = 360f;
            panelHeight = 140f;

            scrollSpeed = 25f;
            stripeSpacing = 36f;
            stripeWidth = 10f;
        }};

        // Coral

        boriumCoral = new SlimeMold("borium-coral"){{
            solid = false;
        }};
        
        // Turret

        tension = new BoostPowerTurret("tension"){{

            size = 4;
            outlineRadius = 0;
            range = 320f;
            health = 2500;
            envEnabled = -1;
            shootSound = Sounds.shootScathe;

            coolant = consumeCoolant(0.33334f);
            shootWarmupSpeed = 0.05f;
            minWarmup = 0.9f;
            consumePower(1f);

            databaseTag = "gier";
            researchCostMultiplier = 0.05f;
            rotateSpeed = 0f;
            recoil = 0f;
            shootY = 0f;
            hasShadow = false;
            customShadow = true;
            category = Category.turret;
            reload = 95f;
            shake = 0.65f;
            shootEffect = Fx.none;

            boostItem = GierItems.graphite;

            requirements(Category.turret, with(
                GierItems.lead, 250,
                GierItems.copper, 250
            ));

            buildTime = 300f;
            rotate = false;
            shootCone = 180f;
            inaccuracy = 0f;
            shootType = new BulletType(){{
                speed = 30f;
                lifetime = 10f;
                damage = 0f;
                collides = false;
                instantDisappear = true;
                despawnHit = true;
                fragBullets = 4;
                fragSpread = 90f;
                fragRandomSpread = 0f;
                fragVelocityMin = 1f;
                fragVelocityMax = 1f;
                hitEffect = new MultiEffect(
                    new ParticleEffect(){{
                        lifetime = 32f;
                        colorFrom = Color.valueOf("ff8545c2");
                        colorTo = Color.valueOf("7c3f3f00");
                        region = "circle-shadow";
                        particles = 132;
                        heightTo = 0.5f;
                        cone = 360f;
                        sizeFrom = 3f;
                        sizeTo = 7f;
                        cap = false;
                        layer = 109f;
                        length = 44f;
                    }},
                    new ParticleEffect(){{
                        colorFrom = Color.valueOf("ff8545c2");
                        colorTo = Color.valueOf("e23000ff");
                        lifetime = 66f;
                        cone = 360f;
                        sizeFrom = 2.4f;
                        sizeTo = 0f;
                        cap = false;
                        layer = 64f;
                        length = 64f;
                        particles = 35;
                        interp = arc.math.Interp.sineOut;
                    }}
                );

                fragBullet = new MissileBulletType(1f, 65f){{
                    trailEffect = Fx.none;
                    trailChance = 0.25f;
                    trailWidth = 2f;
                    width = 10f;
                    height = 17f;
                    lifetime = 120f;
                    homingPower = 0.1f;
                    homingDelay = 20f;
                    homingRange = 300f;
                    impact = true;
                    knockback = 15f;
                    trailLength = 12;
                    trailChance = 0f;
                    trailInterval = 0.2f;
                    trailRotation = true;

                    trailEffect = new MultiEffect(
                        new ParticleEffect(){{
                            colorFrom = Color.valueOf("ff8545c2");
                            colorTo = Color.valueOf("7c3f3f33");
                            region = "circle-shadow";
                            particles = 2;
                            heightTo = 0.5f;
                            lifetime = 22f;
                            cone = 45f;
                            sizeFrom = 3f;
                            sizeTo = 7f;
                            cap = false;

                            layer = 109f;

                        }},

                        new ParticleEffect(){{
                            colorFrom = Color.valueOf("ff8545c2");
                            colorTo = Color.valueOf("e23100ff");
                            particles = 2;
                            heightTo = 0.5f;
                            lifetime = 33f;
                            cone = 22.5f;
                            sizeFrom = 1.7f;
                            sizeTo = 0f;
                            cap = false;
                            layer = 64f;
                            length = 44f;
                        }}
                    );

                    damage = 65f;
                    splashDamage = 20f;
                    splashDamageRadius = 40f;
                    scaledSplashDamage = true;
                    frontColor = Color.valueOf("7d4c27");
                    accel = 0.045f;
                    hitEffect = new MultiEffect(

                        new ParticleEffect(){{
                            lifetime = 44f;
                            colorFrom = Color.valueOf("ff854588");
                            colorTo = Color.valueOf("ff854500");
                            region = "circle-shadow";
                            particles = 1;
                            sizeFrom = 13f;
                            sizeTo = 65f;
                            cap = false;
                            length = 0f;
                            interp = arc.math.Interp.sineOut;
                        }},
                        new WrapEffect(Fx.titanExplosionFrag, Color.valueOf("ff8545ff"))
                    );

                    hitSound = Sounds.unitExplode3;
                    despawnHit = true;
                    hitShake = 6.5f;

                }};

            }};

            elevation = 0f;
            drawer = new DrawTurret(){{
                basePrefix = "-lid";
                parts.add(new RegionPart("-lid"){{
                    growX = -0.25f;
                    growY = -0.25f;
                    color = Color.white;
                    colorTo = Color.valueOf("8f8f8f7f");
                }});
                }};
            }};

        momentum = new MinigunTurret("momentum"){{
            requirements(Category.turret, with(GierItems.copper, 200, GierItems.lead, 200, GierItems.silicon,150));
            researchCostMultiplier = 0.2f;
            size = 4;

            databaseTag = "gier";
            inaccuracy = 15f;
            shootSound = Sounds.shootCyclone;
            reload = 3f;

            health = 2500;
            baseExplosiveness = 150f;
            range = 400f;
            acceleration = 500f;

            outlineColor = Color.valueOf("2f2f3f");
            coolant = consumeCoolant(0.5f);
            
            ammo(
                GierItems.copper, new FlakBulletType(8f, 6){{
                    ammoMultiplier = 2f;
                    shootEffect = Fx.shootSmall;
                    reloadMultiplier = 0.8f;
                    width = 6f;
                    height = 11f;
                    hitEffect = Fx.flakExplosion;
                    splashDamage = 25f;
                    splashDamageRadius = 25f;
                    lifetime = 50f;
                    
                    fragBullet = new BasicBulletType(3f, 12, "bullet"){{
                        width = 5f;
                        height = 12f;
                        shrinkY = 1f;
                        lifetime = 20f;
                        despawnEffect = Fx.none;
                    }};
                    fragBullets = 2;
                    explodeRange = 20f;
                    collidesGround = true;

                    backColor = hitColor = trailColor = Pal.copperAmmoBack;
                    frontColor = Pal.copperAmmoFront;
                    despawnEffect = Fx.hitBulletColor;
                }},

                GierItems.metaglass, new FlakBulletType(8f, 6){{
                    ammoMultiplier = 2f;
                    shootEffect = Fx.shootSmall;
                    reloadMultiplier = 0.8f;
                    width = 6f;
                    height = 11f;
                    hitEffect = Fx.flakExplosion;
                    splashDamage = 45f;
                    splashDamageRadius = 25f;
                    lifetime = 50f;
                    fragBullet = new BasicBulletType(3f, 12, "bullet"){{
                        width = 5f;
                        height = 12f;
                        shrinkY = 1f;
                        lifetime = 20f;
                        backColor = Pal.gray;
                        frontColor = Color.white;
                        despawnEffect = Fx.none;
                    }};
                    fragBullets = 4;
                    explodeRange = 20f;
                    collidesGround = true;

                    backColor = hitColor = trailColor = Pal.glassAmmoBack;
                    frontColor = Pal.glassAmmoFront;
                    despawnEffect = Fx.hitBulletColor;
                }},

                GierItems.surgeAlloy, new BasicBulletType(8f, 28){{
                    width = 11f;
                    height = 20f;
                    lifetime = 54f;
                    shrinkX = 0.4f;
                    shrinkY = 0f;
                    shootEffect = Fx.shootBig;
                    hitEffect = Fx.blastExplosion;
                    trailParam = 0.5f;
                    lightning = 2;
                    lightningLength = 6;
                    lightningColor = Pal.surge;
                    
                    lightningDamage = 20;
                    despawnSound = Sounds.shockBullet;
                    bulletInterval = 4f;

                    intervalBullet = new LightningBulletType(){{
                        damage = 5f;
                        lightningLength = 3;
                        lightningLengthRand = 4;
                        lightningColor = Pal.surge;
                        hitEffect = Fx.hitLancerLow;
                    }};
                }}
            );
            
            drawer = new DrawTurret("reinforced-"){{
                parts = Seq.with(
                    new RegionPart("-barrel"){{
                        progress = PartProgress.reload;
                        layerOffset = -0.0091f;
                        y = -1f;
                        moveX = 3.5f;
                        outlineLayerOffset = -1f;
                    }},
                    new RegionPart("-barrel"){{
                        y = -1f;
                        x = 3.5f;
                        layerOffset = -0.01f;
                        progress = PartProgress.reload;
                        outlineLayerOffset = -1f;
                        moveX = -3.5f;
                    }},
                    new RegionPart("-barrel"){{
                        y = -1f;
                        x = -3.25f;
                        layerOffset = -0.009f;
                        progress = PartProgress.reload;
                        outlineLayerOffset = -1f;
                        moveX = 3.5f;
                    }},
                    new RegionPart("-barrel"){{
                        progress = PartProgress.reload;
                        layerOffset = -0.011f;
                        y = -1f;
                        moveX = -1.75f;
                        x = 1.75f;
                        outline = false;
                    }},
                    new RegionPart("-barrel"){{
                        progress = PartProgress.reload;
                        layerOffset = -0.01f;
                        y = -1f;
                        moveX = -1.75f;
                        x = -1.75f;
                        outlineLayerOffset = -1f;
                    }}
                );
            }};
        }};

        pressure = new LightningTurret("pressure"){{
            size = 4;
            baseExplosiveness = 75f;

            requirements(Category.turret, ItemStack.with(
                GierItems.lead, 400,
                GierItems.copper, 250,
                GierItems.beryllium, 150,
                GierItems.plastanium, 100
            ));

            envEnabled = -1;
            researchCostMultiplier = 0.5f;
            consumePower(5f);

            range = 200f;
            damage = 40f;
            reload = 20f;
            lightningColor = Color.valueOf("ffaa5f");
        }};


        siphon = new BoostPowerTurret("siphon"){{
            
            requirements(Category.turret, with(GierItems.lead, 2500, GierItems.copper, 2373725));
            size = 4;

            reload = 120f;
            boostItem = GierItems.thorium;
            
            range = 8f * 60f;
            consumePower(5f);
            shootType = new DepletorBulletType(8f, 140f){{
                lifetime = 60f;
                armorMultiplier = -25f;
                
                width = height = 0f;

                damage = 15f;
                splashDamage = 50f;
                splashDamageRadius = 8f;

                trailEffect = GierFx.monolithicFlame;
                trailChance = 1f;
                
            }};
                
        }};

    pulverize = new ItemTurret("pulverize"){{
        
    requirements(Category.turret, with(
        GierItems.lead, 375,
        GierItems.graphite, 105,
        GierItems.silicon, 75,
        GierItems.titanium, 115,
        GierItems.beryllium, 115
    ));

    size = 4;
    range = 180f;
    outlineRadius = 0;

    shake = 2.5f;
    shootSound = Sounds.payloadDrop1;
    envEnabled = Env.any;

    drawer = new DrawTurret("reinforced-");

    recoil = 3.45f;
    recoilTime = 22.5f;
    reload = 12f;

    consume(new ConsumeCoolant(0.33334f){{
        allowGas = false;
    }});

    ammo(
        GierItems.metaglass, new BasicBulletType(8f, 30f){{
            frontColor = Color.white;
            backColor = Color.white;
            trailColor = Color.valueOf("ebeef5");

            width = 12.5f;
            height = 17.5f;
            trailLength = 6;
            knockback = 1.25f;

            lifetime = 22f;
            fragRandomSpread = 45f;

            fragBullets = 3;
            pierce = true;
            pierceCap = 3;

            fragBullet = new BasicBulletType(18f, 1f){{
                frontColor = Color.white;
                backColor = Color.white;
                trailColor = Color.valueOf("ebeef5");

                sprite = "gr-square";
                spin = 3.5f;
                drag = 0.044f;
                lifetime = 90f;

                sticky = true;
                lightning = 4;
                lightningColor = Color.valueOf("ebeef5");
            }};
        }},

        GierItems.plastanium, new BasicBulletType(8f, 25f){{
            frontColor = Color.valueOf("d8d97f");
            backColor = Color.valueOf("d8d97f");
            trailColor = Color.valueOf("fffac6");

            width = 12.5f;
            height = 17.5f;
            trailLength = 6;
            knockback = 1.25f;

            lifetime = 22f;
            hitEffect = Fx.plasticExplosion;

            splashDamage = 25f;
            splashDamageRadius = 23f;
            status = StatusEffects.melting;

            fragRandomSpread = 45f;
            fragBullets = 3;
            pierce = true;
            pierceCap = 4;

            fragBullet = new BasicBulletType(18f, 2.2f){{
                frontColor = Color.valueOf("d8d97f");
                backColor = Color.valueOf("d8d97f");
                trailColor = Color.valueOf("fffac6");

                sprite = "gr-triangle";
                drag = 0.044f;
                lifetime = 90f;
                despawnEffect = Fx.none;

                hitEffect = Fx.plasticExplosionFlak;
                spin = 3.5f;

                sticky = true;
                lightning = 4;
                lightningColor = Color.clear;
            }};
        }},

        GierItems.oxide, new BasicBulletType(8f, 25f){{
            frontColor = Color.valueOf("e4ffd6");
            backColor = Color.valueOf("e4ffd6");
            trailColor = Color.valueOf("e4ffd6");

            width = 12.5f;
            height = 17.5f;
            trailLength = 6;
            knockback = 1.25f;

            pierceCap = 2;
            pierce = true;

            lifetime = 33f;
            hitEffect = Fx.smeltsmoke;
            hitColor = Color.valueOf("e4ffd6");

            splashDamage = 45f;
            splashDamageRadius = 30f;
            status = StatusEffects.corroded;
        }},

        GierItems.thorium, new BasicBulletType(8f, 35f){{
            armorMultiplier = 0.4f;

            frontColor = Color.valueOf("B58DA5FF");
            backColor = Color.valueOf("B58DA5FF");
            trailColor = Color.valueOf("B58DA5FF");

            width = 12.5f;
            height = 17.5f;
            trailLength = 6;
            knockback = 0.45f;
            impact = true;

            lifetime = 33f;
            rangeChange = 84f;

            hitEffect = Fx.titanExplosionFrag;
            hitColor = Color.valueOf("B58DA5FF");

            status = StatusEffects.slow;
            statusDuration = 45f;
            reloadMultiplier = 0.85f;

            fragBullets = 1;
            fragBullet = new BasicBulletType(){{
                damage = 0f;

                splashDamage = 50f;
                splashDamageRadius = 45f;
                instantDisappear = true;
                despawnHit = true;

                status = StatusEffects.melting;
                statusDuration = 180f;
            }};
        }}, 
        
        GierItems.surgeAlloy, new BasicBulletType(8f, 33f){{
                lifetime = 33f;                
                damage = 3f;
            
                shootEffect = Fx.shootBig;
                    hitEffect = Fx.blastExplosion;
                    trailParam = 0.5f;
                    lightning = 2;
                    lightningLength = 6;
                    lightningColor = Pal.surge;
                    
                    lightningDamage = 12;
                    despawnSound = Sounds.shockBullet;
                    bulletInterval = 4f;

                    intervalBullet = new LightningBulletType(){{
                        damage = 5f;
                        lightningLength = 3;
                        lightningLengthRand = 4;
                        lightningColor = Pal.surge;
                        hitEffect = Fx.hitLancerLow;
                    }};
                
            }}
    );
}};
        
        // Distribution

        rail = new StackConveyor("rail"){{
            requirements(Category.distribution, with(GierItems.copper, 1));
            researchCostMultiplier = 0.05f;

            envEnabled = -1;
            speed = 0.01667f;
            baseEfficiency = 1f;

            databaseTag = "gier";
            alwaysUnlocked = true;

        }};

        tungstenRail = new OpenStackConveyor("tungsten-rail"){{
            requirements(Category.distribution, with(GierItems.copper, 3, GierItems.tungsten, 1));
            researchCostMultiplier = 0.5f;

            envEnabled = -1;
            speed = 0.01667f;
            baseEfficiency = 1f;
        }};
        
        railOverflow = new ConfigGate("rail-overflow"){{
            requirements(Category.distribution, with(GierItems.lead, 20, GierItems.copper, 10));
            databaseTag = "gier";
            researchCostMultiplier = 0.15f;
            baseExplosiveness = 10f;
        }};

        overheadBelt = new OmniDirectionalBridge("overhead-belt"){{
            requirements(Category.distribution, with(GierItems.lead, 20, GierItems.silicon, 20));
            researchCostMultiplier = 0.15f;
            range = 5;

            customShadow = true;
            baseExplosiveness = 40f;
            itemCapacity = 10;
            
            envEnabled = -1;
            databaseTag = "gier";
            alwaysUnlocked = true;
        }};

        droneFacility = new UnitCargoLoader("drone-facility"){{
            requirements(Category.distribution, with(GierItems.lead, 150, GierItems.copper, 100));
            size = 2;
            baseExplosiveness = 20f;

            unitType = GierUnitTypes.carrier;
            customShadow = true;
            databaseTag = "gier";

            itemCapacity = 300;
            envEnabled = -1;
            polyRadius = 5.5f;

            consumePower(0.5f);
        }};

        facilityDropzone = new UnitCargoUnloadPoint("facility-dropzone"){{
            requirements(Category.distribution, with(GierItems.lead, 200, GierItems.copper, 150));
            size = 2;
            baseExplosiveness = 15f;

            customShadow = true;
            dumpTime = 1;
            staleTimeDuration = 1f;

            databaseTag = "gier";

            itemCapacity = 200;
            envEnabled = -1;
        }};

        fluidSilo = new LiquidRouter("fluid-silo"){{
            requirements(Category.liquid, with(
                GierItems.titanium, 50,
                GierItems.metaglass, 150
            ));

            size = 2;
            liquidPadding = 2f;
            liquidCapacity = 250f;
            squareSprite = false;

            researchCostMultiplier = 0.25f;
            databaseTag = "gier";
        }};

        fluidTank = new LiquidRouter("fluid-tank"){{
            requirements(Category.liquid, with(
                GierItems.tungsten, 100,
                GierItems.metaglass, 300
            ));

            size = 3;
            liquidPadding = 2f;
            liquidCapacity = 1250f;
            squareSprite = false;

            researchCostMultiplier = 0.25f;
            databaseTag = "gier";
        }};

        fluidJunction = new Junction("fluid-junction"){{
            requirements(Category.liquid, with(GierItems.lead, 15, GierItems.plastanium, 5));
            databaseTag = "adv-plastanium";
        }};

            mechanicalSiphon = new Pump("mechanical-siphon"){{
                requirements(Category.liquid,
                with(
                    GierItems.lead, 150,
                    GierItems.metaglass, 50
                ));

                explosivenessScale = 5f;
                databaseTag = "gier";
                priority = 1.5f;
                pumpAmount = 0.02084f;
            }};
        
           electricSiphon = new Pump("electric-siphon"){{
            size = 2;
            explosivenessScale = 5f;

            requirements(Category.liquid,
                with(
                    GierItems.titanium, 50,
                    GierItems.beryllium, 50,
                    GierItems.metaglass, 150,
                    GierItems.thorium, 50
                )
            );

            databaseTag = "adv-thorium";
            priority = 1.5f;
            pumpAmount = 0.0625f;

            consumePower(0.33334f);
        }};
        
        // Production

        hydroDrill = new Drill("hydro-drill"){{
            requirements(Category.production, with(GierItems.lead, 25, GierItems.copper, 25));
            consumePower(0.08334f);
            consumeLiquid(Liquids.water, 0.08334f).boost();
            researchCostMultiplier = 0.05f;

            envEnabled = -1;
            databaseTag = "gier";
            squareSprite = false;

            liquidBoostIntensity = 2f;
            conductivePower = true;
            outputsPower = true;

            size = 2;
            customShadow = true;
            baseExplosiveness = 3f;
            drillTime = 180f;
            tier = 2;
        }};

        tonCrusher = new Drill("ton-crusher"){{
            requirements(Category.production, with(GierItems.lead, 250, GierItems.copper, 250, GierItems.silicon, 200, GierItems.metaglass, 100));
            consumePower(2f);
            consumeLiquid(Liquids.water, 10f / 60f).boost();
            researchCostMultiplier = 0.15f;

            envEnabled = -1;
            databaseTag = "gier";
            squareSprite = false;

            liquidBoostIntensity = 2f;
            conductivePower = true;
            outputsPower = true;

            size = 3;
            baseExplosiveness = 85f;
            drillTime = 120f;
            tier = 3;
        }};

        heavyExcavator = new Drill("heavy-excavator"){{
            requirements(Category.production, with(GierItems.lead, 500, GierItems.silicon, 300, GierItems.thorium, 150));
            consumePower(3f);
            consumeLiquid(Liquids.water, 10f / 60f);
            consumeLiquid(Liquids.cryofluid, 5f / 60f).boost();
            researchCostMultiplier = 0.25f;

            envEnabled = -1;
            databaseTag = "gier";
            squareSprite = false;

            liquidBoostIntensity = 2f;
            conductivePower = true;
            outputsPower = true;
            rotateSpeed = 8f;
            
            size = 4;
            baseExplosiveness = 85f;
            drillTime = 60f;
            tier = 4;
        }};
        
        precipiceGrinder = new WallCrafter("precipice-grinder"){{
            requirements(Category.production, with(GierItems.lead, 100, GierItems.copper, 100, GierItems.silicon, 50, GierItems.titanium, 50));
            consumePower(2f);
            researchCostMultiplier = 0.15f;

            consumeLiquid(Liquids.water, 0.08334f).boost();
            size = 2;
            drillTime = 120f;
            
            baseExplosiveness = 50f;
            hasLiquidBooster = true;
            rotateSpeed = 5f;
        }};
        
        // Crafting

        sunderFurnace = new GenericCrafter("sunder-furnace"){{
            requirements(Category.crafting, with(GierItems.lead, 1000, GierItems.copper, 1000));
            size = 4;
            researchCostMultiplier = 0.1f;

            databaseTag = "gier";
            baseExplosiveness = 200f;
            craftTime = 5f * 60f;

            itemCapacity = 100;
            consumeItems(with(GierItems.lead, 25, GierItems.graphite, 25, GierItems.sand, 50));
            outputItems = with(GierItems.silicon, 25, GierItems.metaglassChunk, 25);

            baseExplosiveness = 250f;
            
            envEnabled = -1;
            consumePower(5);
            drawer = new DrawMulti(
            new DrawRegion("-bottom"),
            new DrawArcSmelt(),
            new DrawDefault()
            );

        }};
        
        industrialTrimmer = new MultiCrafter("industrial-trimmer"){{
            requirements(Category.crafting, with(GierItems.lead, 250, GierItems.copper, 250));
            size = 3;
            researchCostMultiplier = 0.1f;

            databaseTag = "gier";
            baseExplosiveness = 150f;
            itemCapacity = 40;

            recipes = new MultiCrafter.Recipe[]{
                new MultiCrafter.Recipe(with(GierItems.metaglassChunk, 20), with(GierItems.metaglass, 20), 100f, "gier-java-metaglass"),
                new MultiCrafter.Recipe(with(GierItems.scrap, 20), with(GierItems.lead, 10, GierItems.copper, 10, GierItems.graphite, 5), 100f, "item-scrap")
            };

            envEnabled = -1;
            consumePower(5);
            drawer = new DrawMulti(
            new DrawRegion("-bottom"),
            new DrawPistons() {{
                suffix = "-piston-0";
                sides = 1;
                sinMag = 20f;
                sinScl = 6;
                lenOffset = -18f;
            }},
            new DrawPistons() {{
                suffix = "-piston-0";
                angleOffset = 90f;
                sinOffset = 60f;
                sides = 1;
                sinMag = 20f;
                sinScl = 6;
                lenOffset = -18f;
            }},
            new DrawDefault()
            );
        }};

        plastaniumCrusher = new GenericCrafter("plastanium-crusher"){{
        size = 3;
        requirements(Category.crafting,
            ItemStack.with(
                GierItems.lead, 400,
                GierItems.copper, 250,
                GierItems.silicon, 150,
                GierItems.metaglass, 100,
                GierItems.titanium, 50
            )
        );

    squareSprite = false;
    baseExplosiveness = 25f;
    envEnabled = -1;

    itemCapacity = 80;
    liquidCapacity = 80;

    consumePower(3.66667f);
    consumeItems(with(GierItems.titanium, 40));
    consumeLiquid(Liquids.oil, 15f / 60f);
            
    outputItem = new ItemStack(GierItems.plastanium, 20);
    craftTime = 1500f;

    researchCostMultiplier = 0.5f;
    databaseTag = "adv-plastanium";

    craftEffect = new MultiEffect(
        Fx.coalSmeltsmoke,

        new ParticleEffect(){{
            particles = 16;
            colorFrom = Color.valueOf("4f4f4f");
            colorTo = Color.valueOf("6f6f6f");
            baseLength = 10f;
            sizeFrom = 12f;
            length = 0f;
            sizeTo = 0f;
            interp = Interp.sineOut;
            layer = 22f;
            lifetime = 300f;
        }},

        new ParticleEffect(){{
            particles = 32;
            colorFrom = Color.valueOf("4f4f4f");
            colorTo = Color.valueOf("6f6f6f");
            length = 34f;
            sizeFrom = 4f;
            sizeTo = 0f;
            interp = Interp.sineOut;
            layer = 29f;
        }},

        new ParticleEffect(){{
            particles = 1;
            length = 0f;
            region = "gier-java-plastanium-crusher-bottom";
            lifetime = 180f;
            layer = 30.025f;
            sizeTo = 12f;
            sizeFrom = 12f;
            lightScl = 0f;
        }},

        new SeqEffect(
            new ParticleEffect(){{
                particles = 1;
                length = 0f;
                region = "gier-java-plastanium-crusher-crusher";
                lifetime = 30f;
                sizeTo = 8f;
                sizeFrom = 12f;
                clipSize = 10f;
                colorTo = Color.valueOf("8f8f8f");
                interp = Interp.bounceOut;
            }},
            new ParticleEffect(){{
                particles = 1;
                length = 0f;
                region = "gier-java-plastanium-crusher-crusher";
                lifetime = 150f;
                sizeTo = 12f;
                sizeFrom = 8f;
                clipSize = 10f;
                colorFrom = Color.valueOf("8f8f8f");
                colorTo = Color.white;
                interp = Interp.bounceOut;
                }}
                ){{
            layer = 30.05f;
        }}
            );
        }};


        dihydrogenShaft = new AttributeCrafter("dihydrogen-shaft"){{
        requirements(Category.production, with(
        GierItems.lead, 450,
        GierItems.metaglass, 200,
        GierItems.silicon, 100
        ));

        size = 3;
        squareSprite = false;

        attribute = GierAttribute.carbon;
        priority = 1.5f;
        boostScale = 1f / 9f;
            
        outputLiquid = new LiquidStack(Liquids.water, 0.16667f);
        liquidCapacity = 10f;

        craftTime = 45f;
        baseEfficiency = 0f;
        minEfficiency = 0.25f;

        consumeItem(GierItems.graphite, 1);
        ambientSoundVolume = 0.2f;

        updateEffectChance = 1f;
        updateEffectSpread = 1f;
        updateEffect = new ParticleEffect(){{
        sizeFrom = 3f;
        particles = 1;
        baseLength = 10f;
        sizeTo = 5f;
        length = 14.5f;
        layer = 61f;
        lifetime = 40f;
        colorFrom = Color.valueOf("596ab866");
        colorTo = Color.valueOf("ffffff00");
        interp = Interp.sineOut;
        }};

        drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawLiquidTile(Liquids.water, 2f),
        new DrawBlurSpin("-rotator", 5f){{
          blurThresh = 1f;  
        }},
        new DrawDefault()
        );

            envEnabled = -1;
            researchCostMultiplier = 0.34f;
        }};
     
        industrialBorehole = new AttributeCrafter("industrial-borehole"){{
        requirements(Category.production, with(
        GierItems.lead, 2000,
        GierItems.metaglass, 2000,
        GierItems.tungsten, 750,
        GierItems.thorium, 250
        ));

        size = 4;
        squareSprite = false;

        attribute = GierAttribute.carbon;
        priority = 5f;
        boostScale = 1f / 16f;
            
        outputLiquid = new LiquidStack(Liquids.water, 2.5f);
        liquidCapacity = 2000f;

        craftTime = 45f;
        baseEfficiency = 0f;
        minEfficiency = 0.25f;

        consumePower(2.5f);
        ambientSoundVolume = 0.2f;

        updateEffectChance = 1f;
        updateEffectSpread = 1f;
        updateEffect = new ParticleEffect(){{
        sizeFrom = 3f;
        particles = 1;
        baseLength = 10f;
        sizeTo = 5f;
        length = 14.5f;
        layer = 61f;
        lifetime = 40f;
        colorFrom = Color.valueOf("596ab866");
        colorTo = Color.valueOf("ffffff00");
        interp = Interp.sineOut;
        }};

        drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawLiquidTile(Liquids.water, 2f),
        new DrawDefault()
        );

            envEnabled = -1;
            researchCostMultiplier = 0.5f;
        }};

        oxidizationReactor = new GenericCrafter("oxidization-reactor"){{
            
    size = 4;
    squareSprite = false;
    customShadow = true;

    health = 1250;
    armor = 5f;
    baseExplosiveness = 105f;

    itemCapacity = 70;
    liquidCapacity = 10f;
    ignoreLiquidFullness = true;

    outputItem = new ItemStack(GierItems.oxide, 15);
    outputLiquid = new LiquidStack(Liquids.hydrogen, 0.08334f);
    outputsLiquid = true;

    craftTime = 300f;

    requirements(Category.crafting,
        with(
            GierItems.lead, 400,
            GierItems.copper, 400,
            GierItems.graphite, 150,
            GierItems.silicon, 250,
            GierItems.metaglass, 100,
            GierItems.beryllium, 100
        )
    );

    envEnabled = -1;
    consumePower(4.5f);
    consumeItem(GierItems.beryllium, 35);
    consumeLiquid(Liquids.water, 0.16667f);

    drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawLiquidTile(Liquids.water, 5f),
        new DrawBubbles(Color.valueOf("596ab8ff")),
        new DrawCrucibleFlame(),
        new DrawLiquidTile(Liquids.hydrogen, 5f){{
            alpha = 0.5f;
        }},
        new DrawDefault(),
        new DrawGlowRegion("-heat"){{
            color = Color.valueOf("ff795e");
            glowScale = 12.5f;
        }}
    );
}};

    surgeFurnace = new MultiCrafter("surge-furnace"){{

    size = 4;
    customShadow = true;

    baseExplosiveness = 75f;
    itemCapacity = 80;
    recipes = new MultiCrafter.Recipe[]{
            new MultiCrafter.Recipe(with(GierItems.copper, 30, GierItems.lead, 40, GierItems.titanium, 20), with(GierItems.surgeAlloy, 10), 600f, "item-surge-alloy")
        };
        
    requirements(Category.crafting,
        ItemStack.with(
            GierItems.lead, 400,
            GierItems.copper, 400,
            GierItems.titanium, 250,
            GierItems.silicon, 250,
            GierItems.metaglass, 200
        )
    );

    consumePower(5f);
    envEnabled = -1;

    drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawCrucibleFlame(),
        new DrawDefault(),
        new DrawGlowRegion(){{
            color = Color.valueOf("f3e979");
            alpha = 0.6f;
        }}
    );
}};
        
    thermalForge = new AttributeCrafter("thermal-forge"){{

    size = 5;
    squareSprite = false;
    customShadow = true;

    health = 2500;
    itemCapacity = 80;
    craftTime = 600f;

    attribute = Attribute.heat;
    maxBoost = 1.5f;
    boostScale = 0.04f;

    outputItem = new ItemStack(GierItems.denseAlloy, 20); //Placeholder item

    requirements(Category.crafting,
        ItemStack.with(
            GierItems.lead, 500,
            GierItems.copper, 500,
            GierItems.silicon, 250,
            GierItems.titanium, 250,
            GierItems.metaglass, 100,
            GierItems.plastanium, 100
        )
    );

    consumeItems(
        ItemStack.with(
            GierItems.plastanium, 20,
            GierItems.copper, 40,
            GierItems.beryllium, 20,
            GierItems.thorium, 20
        )
    );

    envEnabled = -1;
    researchCostMultiplier = 0.5f;

    drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawCrucibleFlame(){{
            flameColor = Color.valueOf("ff795e");
            midColor = Color.valueOf("ffaa5f");
        }},
        new DrawDefault(),
        new DrawGlowRegion("-glow"){{
            alpha = 0.5f;
            color = Color.valueOf("ff795e");
        }}
    );
}};

        fabricatorMill = new GenericCrafter("fabricator-mill"){{

    size = 4;
    customShadow = true;

    itemCapacity = 120;
    liquidCapacity = 100f;
    craftTime = 300f;

    baseExplosiveness = 60f;
    explosivenessScale = 70f;

    outputItem = new ItemStack(GierItems.phaseFabric, 30);

    requirements(Category.crafting,
        ItemStack.with(
            GierItems.silicon, 250,
            GierItems.beryllium, 250,
            GierItems.metaglass, 200,
            GierItems.thorium, 150
        )
    );

    consumePower(10f);
    consumeItems(
        ItemStack.with(
            GierItems.thorium, 30,
            GierItems.sand, 60
        )
    );
    consumeLiquid(Liquids.ozone, 0.16667f);

    envEnabled = -1;
    drawer = new DrawMulti(
        new DrawRegion("-bottom"),
        new DrawMultiWeave(){{
            rotateSpeed = 1.5f;
            rotateSpeed2 = -1.5f;
        }},
        new DrawLiquidTile(Liquids.ozone, 8f){{
            alpha = 0.5f;
        }},
        new DrawDefault(),
        new DrawGlowRegion("-glow"){{
            color = Color.valueOf("FFD37F");
            alpha = 0.65f;
        }}
    );
}};
        
        // Defense

        copperFort = new IntegrityShield("copper-fort"){{
            requirements(Category.defense, with(GierItems.copper, 50, GierItems.lead, 25));
            health = 500;
            sides = 4;
            researchCostMultiplier = 0.05f;

            databaseTag = "gier";
            customShadow = true;
            radius = 56f;

            baseExplosiveness = 50f;
            shieldRotation = 45f;
            cooldownNormal = 0.1f;
            shieldHealth = 500f;
        }};

        scrapMound = new Wall("scrap-mound"){{
            requirements(Category.defense, with(GierItems.scrap, 48));
            size = 2;
            health = 400;
        }};

        alloyBarracade = new Wall("alloy-barracade"){{
            requirements(Category.defense, with(GierItems.scrap, 24, GierItems.copper, 24));
            size = 2;
            health = 1200;
            armor = 3f;
        }};

        insulatedWall = new Wall("insulated-wall"){{
            requirements(Category.defense, with(GierItems.silicon, 24, GierItems.scrap, 24));
            size = 2;
            health = 3600;
            insulated = true;
            armor = 3f;
        }};

        titaniumBarracade = new Wall("titanium-barracade"){{
            requirements(Category.defense, with(GierItems.titanium, 24, GierItems.scrap, 24));
            size = 2;
            health = 10800;
            armor = 3f;
        }};

        denseBarracade = new Wall("dense-barracade"){{
            requirements(Category.defense, with(GierItems.denseAlloy, 40, GierItems.scrap, 40));
            size = 2;
            health = 32400;
            armor = 8f;
        }};
        
        fusionDome = new IntegrityShield("fusion-dome"){{
           requirements(Category.defense, with(
                GierItems.lead, 750,
                GierItems.copper, 500,
                GierItems.metaglass, 250,
                GierItems.silicon, 250
            ));

            size = 3;
            health = 3500;
            itemCapacity = 0;

            baseExplosiveness = 150f;

            destroyBullet = new ExplosionBulletType(1500f, 120f){{
                instantDisappear = true;
                despawnHit = true;
                scaledSplashDamage = true;
                hitEffect = Fx.reactorExplosion;
                hitShake = 45f;
            }};

            radius = 160f;
            sides = 4;
            shieldHealth = 4500f;
            shieldRotation = 45f;

            cooldownNormal = 15f;
            cooldownBrokenBase = 6.3f;

            envEnabled = -1;
            squareSprite = false;
            consume(new MinPowerConsumption(10f, 0.0f, 0.75f, false));

            researchCostMultiplier = 0.35f;
            databaseTag = "gier";
        }};
        
        // Power

        transitNode = new TransitNode("transit-node"){{
            requirements(Category.power, with(GierItems.copper, 10));
            range = 6;
            baseColor = Pal.accent;

            envEnabled = -1;
            researchCostMultiplier = 0.05f;
            databaseTag = "gier";
        }};

        powerGrid = new TransitNode("power-grid"){{
            requirements(Category.power, with(GierItems.silicon, 10, GierItems.surgeAlloy, 5));
            range = 11;
            baseColor = Pal.accent;

            baseExplosiveness = 25f;
            consumePowerBuffered(100f);
            
            envEnabled = -1;
            researchCostMultiplier = 0.05f;
            databaseTag = "gier";
        }};
        
        photonPanel = new SolarGenerator("photon-panel"){{
            requirements(Category.power, with(GierItems.lead, 25, GierItems.copper, 50));
            customShadow = true;
            size = 2;

            envEnabled = -1;
            databaseTag = "gier";
            researchCostMultiplier = 0.05f;

            baseExplosiveness = 10f;

            powerProduction = 0.166667f;
            alwaysUnlocked = true;
            drawer = new DrawMulti(
            new DrawDefault(),
            new DrawGlowRegion(){{
                color = Color.valueOf("6f6f6f");
            }});
        }};

        photonCell = new SolarGenerator("photon-cell"){{

    size = 4;
    hasShadow = false;

    health = 2000;
    baseExplosiveness = 150f;
    powerProduction = 7.5f;

    requirements(Category.power,
        ItemStack.with(
            GierItems.lead, 250,
            GierItems.silicon, 200,
            GierItems.thorium, 150,
            GierItems.cualbult, 100
        )
    );

    researchCostMultiplier = 0.75f;
    envEnabled = -1;
    alwaysUnlocked = false;

    drawer = new DrawMulti(
        new DrawRegion(){{
            x = -3.75f;
            y = -3.75f;
            color = Color.valueOf("00000044");
            layer = 23f;
            drawPlan = false;
        }},
        new DrawDefault(),
        new DrawGlowRegion("-glow"){{
            color = Color.white;
            alpha = 0.45f;
        }},
        new DrawRegion("-glint"){{
            drawPlan = false;
        }}
    );
}};
        
        ignitionGenerator = new ConsumeGenerator("ignition-generator"){{
            requirements(Category.power, with(GierItems.lead, 250, GierItems.copper, 200));
            size = 2;

            envEnabled = -1;
            databaseTag = "gier";
            researchCostMultiplier = 0.05f;

            baseExplosiveness = 20f;
            consumeItem(GierItems.graphite);
            powerProduction = 1.5f;

            drawer = new DrawMulti(
            new DrawDefault(),
            new DrawGlowRegion("-glow"){{
                color = Color.valueOf("ff8545ff");
            }});
            
        }};

        electricCapacitor = new Battery("electric-capacitor"){{
            requirements(Category.power, with(GierItems.lead, 50, GierItems.copper, 75));
            drawer = new DrawMulti(
                new DrawDefault(),
                new DrawPower("-power")
            );

            consumePowerBuffered(500f);
            envEnabled = -1;
            baseExplosiveness = 25f;

            health = 500;
        }};

        outpost = new PowerNode("outpost"){{
            requirements(Category.power, with(GierItems.lead, 200, GierItems.copper, 175, GierItems.silicon, 50));
            maxNodes = 2;
            configurable = false;
            laserRange = 60f;
            baseExplosiveness = 30;
            size = 2;
            laserColor2 = Color.valueOf("9f7f7f");
            laserScale = 0.65f;
            sameBlockConnection = true;
        }};

        wattReactor = new NuclearReactor("watt-reactor"){{
        
        fuelItem = GierItems.graphite;
        heating = 0.065f;

        size = 4;
        health = 3500;
        itemCapacity = 100;
        armor = 5f;
            
        baseExplosiveness = 15f;
        priority = 35f;
        itemDuration = 180f;

        powerProduction = 16.66667f;
        explosionRadius = 13;
        explosionDamage = 4750;
        envEnabled = -1;

        researchCostMultiplier = 0.25f;
        explodeEffect = Fx.reactorExplosion;
        explodeSound = Sounds.explosionCore;

        requirements(Category.power,
            with(
                GierItems.lead, 500,
                GierItems.copper, 500,
                GierItems.silicon, 250,
                GierItems.metaglass, 200,
                GierItems.beryllium, 100
            )
        );

        consumeItems(ItemStack.with(GierItems.graphite, 10));
        consumeLiquid(Liquids.water, 0f);

        drawer = new DrawMulti(
            new DrawRegion("-bottom"),
            new DrawArcSmelt(){{
                drawCenter = false;
            }},
            new DrawCrucibleFlame(){{
                particleInterp = Interp.sineOut;
            }},
            new DrawRegion("-internals"),
            new DrawDefault()
            );
        }};
        
        // Units

        assemblyBay = new AnimatedUnitFactory("assembly-bay", GierUnitTypes.occupy){{
            requirements(Category.units, with(GierItems.lead, 200, GierItems.copper, 150));
            size = 3;
            buildTime = 900f;

            itemCapacity = 100;
            consumeItems(with(GierItems.scrap, 50, GierItems.lead, 25));
            consumeLiquid(Liquids.oil, 1f / 60f);
            
            animations(
                new AnimationOrder(AnimationOrder.AnimationType.construct, 0f, 1f),
                new AnimationOrder(AnimationOrder.AnimationType.weapon, 0.75f, 1f)
            );
        }};

        assemblyReconstructor = new ConfigurableReconstructor("assembly-reconstructor"){{
            requirements(Category.units, with(
                GierItems.copper, 300,
                GierItems.lead, 200,
                GierItems.silicon, 150
            ));

            size = 3;
            health = 1200;
            consumePower(1f);
            
            constructTime = 60f * 20f;
            addUpgrade(GierUnitTypes.occupy, GierUnitTypes.overboard, with(GierItems.lead, 40, GierItems.scrap, 40));
            addUpgrade(GierUnitTypes.occupy, GierUnitTypes.staticu, with(GierItems.copper, 20, GierItems.scrap, 60));
        }};

        crane = new ClawBlock("crane"){{
            requirements(Category.units, with(GierItems.silicon, 50, GierItems.lead, 175));
            range = 2;

            upperArmLength = forearmLength = 12f;
            
            anyTeam = true;
            consumeLiquid(Liquids.oil, 3f / 60f);
        }};
        
        // Effect

        coreSatellite = new PowerCore("core-satellite"){{
            requirements(Category.effect, with(GierItems.lead, 1000, GierItems.copper, 500));

            databaseTag = "gier";
            squareSprite = false;
            researchCostMultiplier = 0.05f;

            size = 3;
            health = 3000;
            powerProduction = 1f;
            itemCapacity = 2500;
            customShadow = true;
            unitType = GierUnitTypes.restoration;

            alwaysUnlocked = true;
            
        }};

        coreFacility = new PowerCore("core-facility"){{
            requirements(Category.effect, with(GierItems.lead, 1500, GierItems.copper, 1250, GierItems.graphite, 500));

            databaseTag = "gier";
            squareSprite = false;
            researchCostMultiplier = 0.01f;

            size = 4;
            health = 4500;
            powerProduction = 4f;
            itemCapacity = 5000;
            customShadow = true;
            unitType = GierUnitTypes.restoration;

        }};

        crate = new StorageBlock("crate"){{
            requirements(Category.effect, with(GierItems.lead, 200, GierItems.graphite, 50));
            size = 2;

            databaseTag = "gier";
            squareSprite = false;
            researchCostMultiplier = 0.05f;

            baseExplosiveness = 2.5f;
            explosivenessScale = 2.5f;
            flammabilityScale = 1.5f;
        }};

        restorator = new SquareMendProjector("restorator"){{
            requirements(Category.effect, with(GierItems.lead, 200, GierItems.copper, 100));
            customShadow = true;
            baseExplosiveness = 25f;
            researchCostMultiplier = 0.05f;

            databaseTag = "gier";
            range = 84f;
            reload = 60f;

            consumeItem(GierItems.graphite).boost();
            consumePower(0.5f);
            drawer = new DrawMulti(
            new DrawDefault(),
            new DrawPulseShape(true){{
                color = GierPal.metaglassLight;
            }});

            extendedColor = Pal.gray;
            healPercent = 2.5f;
            phaseBoost = 2.5f;
            baseColor = phaseColor = GierPal.metaglassLight;
            phaseRangeBoost = 20f;
        }};

        mendPylon = new SquareMendProjector("mend-pylon"){{
            requirements(Category.effect, with(GierItems.lead, 200, GierItems.copper, 200, GierItems.silicon, 100));
            size = 2;

            customShadow = true;
            baseExplosiveness = 50f;
            researchCostMultiplier = 0.25f;

            databaseTag = "gier";
            range = 128f;
            reload = 60f;

            consumeItem(GierItems.silicon).boost();
            consumePower(1.5f);
            drawer = new DrawMulti(
            new DrawDefault(),
            new DrawBlurSpin("-rotator", 4){{
                blurThresh = 1f;
            }},
            new DrawPulseShape(true){{
                color = GierPal.metaglassLight;
            }});

            extendedColor = Pal.gray;
            healPercent = 6f;
            phaseBoost = 4f;
            baseColor = phaseColor = GierPal.metaglassLight;
            phaseRangeBoost = 80f;
        }};

        exportPlatform = new GierLaunchPad("gier-launch-pad"){{
            requirements(Category.effect, ItemStack.with(GierItems.copper, 200, GierItems.lead, 150, GierItems.silicon, 100));
            size = 3;

            launchTime = 30f * 60f;
            itemCapacity = 20;

            consumePower(2f);     
        }};

        launchPlatform = new Accelerator("launch-platform"){{
            requirements(Category.effect, ItemStack.with(
                         GierItems.copper, 2000, 
                         GierItems.lead, 2000, 
                         GierItems.silicon, 1500, 
                         GierItems.tungsten, 500,
                         GierItems.thorium, 250
                         ));

            size = 5;
            launchBlock = coreSatellite;
            powerBufferRequirement = 5000f;

            //Animation
                chargeRings = 1;
                ringRadBase = 40f;
                ringSpeedup = 0.8f;

                buildDuration = 10f * 60f;
                chargeDuration = 5f * 60f;
                lightningLaunchChance = 0;
        }};

        constructionProjector = new StatusProjector("construction-projector"){{

            requirements(Category.effect, ItemStack.with(GierItems.copper, 250, GierItems.surgeAlloy, 100, GierItems.silicon, 150));

            size = 2;
            range = 15;
            status = GierStatusEffects.constructionOverdrive;

            consumePower(1f);
            customShadow = true;
            drawer = new DrawMulti(
                new DrawRegion(),
                new DrawPulseShape(){{
                    color = Color.valueOf("FFD37F");
                    minStroke = 0f;
                    square = false;
                }}
            );

            
        }};
            
        // Radiation
        
        radialConduit = new RadiationBlock("radial-conduit"){{
            requirements(Category.logic, with(
                GierItems.copper, 15,
                GierItems.tungsten, 5
            ));

            consumeItem(GierItems.thorium);
        }};
        
        // Payload turrets
        kilton = new PayloadTurret("kilton"){{
            requirements(Category.turret, with(GierItems.copper, 400, GierItems.lead, 200, GierItems.silicon, 100, GierItems.metaglass, 100));
            researchCostMultiplier = 0.25f;
            size = 4;

            health = 2500;
            databaseTag = "gier";
            baseExplosiveness = 50f;
            
            inaccuracy = 5f;
            shootSound = Sounds.shootTank;
            ammoPerShot = 1;
            maxAmmo = 3;

            reload = 300f;
            recoilTime = 300f;
            range = 400f;
            
            ammo(
                hydroDrill, new BasicBulletType(8f, 25f, "gier-java-kilton-bullet"){{
                  lifetime = 50f;
                  armorMultiplier = -4f;
                  layer = 52f;
                  backColor = trailColor = hitColor = Liquids.slag.color;
                    frontColor = Color.white;
                    puddleLiquid = Liquids.slag;
                    puddleAmount = 22f;
                    puddleRange = 40f;
                    puddles = 6;
                    status = StatusEffects.melting;
                    ammoMultiplier = 1f;
                    homingPower = 0.01f;
                  splashDamage = 15f;
                    pierce = true;
                  hitShake = 12f;
                  splashDamageRadius = 40f;
                  trailWidth = 3f;
                  trailLength = 10;
                  width = 15f;
                  height = 21f;
                  despawnHit = true;
                  hitEffect = Fx.massiveExplosion;
                }},
                electricCapacitor, new BasicBulletType(8f, 10f, "gier-java-kilton-bullet"){{
                  lifetime = 50f;
                  armorMultiplier = -5f;
                  layer = 52f;
                  backColor = trailColor = hitColor = GierItems.surgeAlloy.color;
                    frontColor = Color.white;
                    status = StatusEffects.shocked;
                    ammoMultiplier = 1f;
                    homingPower = 0.01f;
                  splashDamage = 25f;
                    pierce = true;
                  hitShake = 12f;
                  splashDamageRadius = 76f;
                  trailWidth = 3f;
                  trailLength = 10;
                  width = 15f;
                  height = 21f;
                  despawnHit = true;
                  hitEffect = Fx.massiveExplosion;
                }}
            );

            outlineRadius = 0;
            drawer = new DrawTurret("reinforced-");
        }};
        
    }
}
