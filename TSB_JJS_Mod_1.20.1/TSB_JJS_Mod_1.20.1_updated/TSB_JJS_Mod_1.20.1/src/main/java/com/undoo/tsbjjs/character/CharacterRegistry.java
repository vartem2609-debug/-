package com.undoo.tsbjjs.character;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class CharacterRegistry {
    private static final Map<String, CharacterDefinition> CHARACTERS = new LinkedHashMap<>();

    static {
        // THE STRONGEST BATTLEGROUNDS — current public roster plus separately selectable variants.
        add("tsb_strongest_hero", "The Strongest Hero", "TSB",
                "A direct close-range fighter with powerful finishers.", "Heavy finisher",
                a("Normal Punch", "Consecutive Punches", "Shove", "Uppercut"), "Serious Mode",
                a("Death Counter", "Table Flip", "Serious Punch", "Omni-Directional Punch"), 2.8, 1.15);
        add("tsb_hero_hunter", "Hero Hunter", "TSB",
                "A martial artist built around pressure, counters and combo routes.", "Combo pressure",
                a("Flowing Water", "Lethal Whirlwind Stream", "Hunter's Grasp", "Prey's Peril"), "Rampage",
                a("Water Stream Cutting Fist", "The Final Hunt", "Rock Splitting Fist", "Crushed Rock"), 2.6, 1.12);
        add("tsb_monster_hunter", "Hero Hunter — Monster Form", "TSB",
                "An aggressive alternate martial-arts moveset with heavy pursuit attacks.", "Pursuit",
                a("Doom Dive", "Crowd Buster", "Hammer Heel", "Binding Cloth"), "Limit Breaker",
                a("Hunter's Mark", "Great Fajin", "God Slayer", "Sky Ripping Fist"), 2.7, 1.18);
        add("tsb_cyborg", "Destructive Cyborg", "TSB",
                "A mobile fighter specializing in explosive ranged pressure.", "Blast pressure",
                a("Machine Gun Blows", "Ignition Burst", "Blitz Shot", "Jet Dive"), "Maximum Energy Output",
                a("Thunder Kick", "Speedblitz Dropkick", "Flamewave Cannon", "Incinerate"), 2.5, 1.2);
        add("tsb_ninja", "Deadly Ninja", "TSB",
                "A fast hit-and-run fighter with multi-hit techniques.", "Mobility",
                a("Flash Strike", "Whirlwind Kick", "Scatter", "Explosive Shuriken"), "Can You Even See Me",
                a("Twinblade Rush", "Straight On", "Carnage", "Fourfold Flashstrike"), 2.25, 1.05);
        add("tsb_brutal_demon", "Brutal Demon", "TSB",
                "A heavy brawler whose attacks emphasize knockback and impact.", "Heavy impact",
                a("Homerun", "Beatdown", "Grand Slam", "Foul Ball"), "Pumped Up",
                a("Savage Tornado", "Brutal Beatdown", "Strength Difference", "Death Blow"), 3.0, 1.22);
        add("tsb_blade_master", "Blade Master", "TSB",
                "A precise melee fighter with rapid cuts and counterattacks.", "Precision",
                a("Quick Slice", "Atmos Cleave", "Pinpoint Cut", "Split Second Counter"), "Scorching Blade",
                a("Sunset", "Solar Cleave", "Sunrise", "Atomic Slash"), 2.4, 1.17);
        add("tsb_wild_psychic", "Wild Psychic", "TSB",
                "A control-oriented fighter using telekinetic force and area attacks.", "Area control",
                a("Crushing Pull", "Windstorm Fury", "Stone Coffin", "Expulsive Push"), "Berserk",
                a("Cosmic Strike", "Psychic Ricochet", "Terrible Tornado", "Sky Snatcher"), 2.3, 1.24);
        add("tsb_martial_artist", "Martial Artist", "TSB",
                "A technical striker with aerial attacks and powerful launchers.", "Aerial routes",
                a("Bullet Barrage", "Vanishing Kick", "Whirlwind Drop", "Head First"), "Dragon's Descent",
                a("Grand Fissure", "Twin Fangs", "Earth Splitting Strike", "Last Breath"), 2.65, 1.16);
        add("tsb_tech_prodigy", "Tech Prodigy", "TSB",
                "A gadget fighter with ranged tools and multi-part attacks.", "Gadget control",
                a("Weboom", "Plasma Cannon", "Trinity Tear", "Twin Burst"), "Iron Giant",
                a("Photon Edge", "Photon Dive", "Conquest", "Missiles"), 2.35, 1.2);
        add("tsb_undying_hero", "Undying Hero", "TSB — Early Access",
                "An endurance fighter using close-range tools and ranged sidearms.", "Endurance",
                a("Grave Maker", "Blast Breaker", "Point Blank", "Crossfire"), "Unkillable",
                a("Axe Revival", "Pistol Barrage", "Sniper Line", "Last Stand"), 2.55, 1.12);
        addBaseOnly("tsb_sorcerer", "Sorcerer", "TSB — Private Server",
                "A spatial-control moveset inspired by limitless techniques.", "Spatial control",
                a("Infinity", "Repulse", "Erase", "Attract"), "No Awakening",
                a("Infinity", "Repulse", "Erase", "Attract"), 2.4, 1.15);
        add("tsb_kj", "KJ", "TSB — Exclusive",
                "A high-impact fighter with sweeping attacks and a special ultimate.", "Momentum",
                a("Ravage", "Swift Sweep", "Collateral Ruin", "Spiraling Storm"), "20 Series",
                a("Stoic Bomb", "20-20-20 Dropkick", "Five Seasons", "Unlimited Flex Works"), 2.8, 1.25);

        // JUJUTSU SHENANIGANS — playable, base-only, early-access and special roster entries.
        add("jjs_honored_one", "Honored One", "JJS",
                "A spatial technique specialist with pull, push and domain control.", "Technique mastery",
                a("Lapse Blue", "Reversal Red", "Rapid Punches", "Twofold Kick"), "Six Eyes",
                a("Lapse Blue MAX", "Reversal Red MAX", "Hollow Purple", "Infinite Void"), 2.45, 1.2);
        add("jjs_vessel", "Vessel", "JJS",
                "A close-range brawler with improvised attacks and combo extensions.", "Improvisation",
                a("Cursed Strikes", "Crushing Blow", "Divergent Fist", "Manji Kick"), "King of Curses",
                a("Dismantle", "Open", "Rush", "Malevolent Shrine"), 2.7, 1.14);
        add("jjs_fallen", "The Fallen", "JJS",
                "A destructive curse-user with high-pressure melee techniques.", "Cursed pressure",
                a("Dismantle / Rabbit Escape", "Cleave / Nue", "Rush / Toad", "Cursed Strikes"), "Nitoryū",
                a("Nitoryū", "Lurking Shadow", "Cursed Strikes", "Dismantle"), 2.7, 1.24);
        add("jjs_restless_gambler", "Restless Gambler", "JJS",
                "A momentum fighter built around risk, reward and rapid sequences.", "Luck meter",
                a("Reserve Balls", "Shutter Doors", "Rough Energy", "Fever Breaker"), "Idle Death Gamble",
                a("Lucky Volley", "Lucky Rushdown", "Overwhelming Luck", "Energy Surge"), 2.45, 1.18);
        add("jjs_ten_shadows", "Ten Shadows", "JJS",
                "A summoner using shadow constructs for control and combo pressure.", "Shadow summons",
                a("Rabbit Escape", "Nue", "Toad", "Divine Dog: Totality"), "Insanity",
                a("Max Elephant", "Great Serpent", "Shadow Swarm", "Mahoraga"), 2.35, 1.2);
        add("jjs_mahoraga", "Mahoraga", "JJS",
                "A relentless heavy fighter that adapts during extended combat.", "Adaptation",
                a("Divine Pummel", "Ground Pitch", "Earthquake", "Takedown"), "Ritual",
                a("Adaptation", "World Slash", "Ground Pitch", "Earthquake"), 3.0, 1.3);
        add("jjs_perfection", "Perfection", "JJS",
                "A shape-shifting fighter with deceptive reach and transformation attacks.", "Form shift",
                a("Stockpile", "Soul Fire", "Focus Strike", "Body Repel"), "Essence of the Soul",
                a("Idle Transfiguration", "Body Disfigure", "Spike Wrath", "Embodiment of Self Perfection"), 2.55, 1.2);
        add("jjs_blood_manipulator", "Blood Manipulator", "JJS",
                "A mid-range fighter using precise blood-based projectiles.", "Ranged pressure",
                a("Piercing Blood", "Flowing Red Scale", "Supernova", "Blood Edge"), "Duty As A Brother",
                a("Slicing Exorcism", "Wing King", "Blood Rain", "Plasma Wave"), 2.35, 1.22);
        add("jjs_switcher", "Switcher", "JJS",
                "A tactical fighter who changes positions and interrupts opponents.", "Position swap",
                a("Swift Kick", "Brute Force", "Pebble Throw", "Elbow Drop"), "False Memories",
                a("Idol's Debut", "Climax Jumping", "Dreams", "Brothers"), 2.6, 1.16);
        add("jjs_defense_attorney", "Defense Attorney", "JJS",
                "A counter-focused fighter built around punishing committed attacks.", "Punish window",
                a("Extended Swings", "Justice Served", "Judgement's Reach", "Pressing Charges"), "Deadly Sentencing",
                a("Execution", "Final Judgement", "Verdict", "Triple Sentence"), 2.4, 1.18);
        add("jjs_cursed_partners", "Cursed Partners", "JJS",
                "A duo fighter combining coordinated melee and spirit pressure.", "Partner assist",
                a("Severing Path", "Resolute Slash", "Outburst", "Second Wind"), "True Love",
                a("Elbow Rush", "Copy", "Energy Ripple", "Authentic Mutual Love"), 2.6, 1.22);
        add("jjs_puppet_master", "Puppet Master", "JJS",
                "A ranged puppet fighter with remote attacks and explosive setups.", "Remote pressure",
                a("Ultra Spin", "Boost On", "Ultra Cannon", "Heat Emission"), "Absolute",
                a("Miracle Cannon", "Pigeon Viola", "Absolute Destruction", "Technique Charge"), 2.3, 1.24);
        add("jjs_head_of_hei", "Head of the Hei", "JJS",
                "A fast precision fighter specializing in rapid approach attacks.", "Speed advantage",
                a("Projection Breaker", "Bleedout", "Decisive Strike", "Cursory Impact"), "Vengeance",
                a("Top Speed", "Flash Freezing", "Tendril Grab", "Time Cell Moon Palace"), 2.5, 1.16);
        add("jjs_salaryman", "Salaryman", "JJS",
                "A measured close-range fighter with timed critical strikes.", "Critical timing",
                a("Cleaving Whirlwind", "Severance Kick", "Blunt Cut", "Stabilize"), "Overtime",
                a("Ratio Breaker", "Sharpen", "Interrogate", "Collapse"), 2.7, 1.2);
        add("jjs_disaster_plants", "Disaster Plants", "JJS",
                "A nature-themed controller using roots, vines and area denial.", "Area denial",
                a("Root Swarm", "Surging Thorns", "Bud Shot", "Defense Response"), "Unwrap",
                a("Root Rampage", "Flower Field", "Cursed Buds", "Shining Sea of Growing Branches"), 2.35, 1.2);
        add("jjs_true_cannon", "True Cannon", "JJS",
                "A projectile specialist with charged shots and explosive finishers.", "Charge shot",
                a("Granite Blast", "Unsatisfied", "Second Helping", "Appetizer"), "Every Last Drop.",
                a("What are you after?", "I had no idea...", "This is what dessert is like!", "You weren't invited."), 2.4, 1.25);
        add("jjs_register", "Register", "JJS",
                "A resourceful fighter using objects and improvised weapon-like props.", "Resourceful",
                a("Gushing Wound", "Homerun", "Littering", "Garage Sale"), "Con Artistry",
                a("Cursed Remedy", "Reset", "Atonement", "Seven Souls"), 2.5, 1.16);
        add("jjs_hired_hunter", "Hired Hunter", "JJS — Early Access",
                "A weaponless assassin archetype with feints, pursuit and precision.", "Ambush",
                a("Flourish", "Transcend", "Debilitate", "Crosscut"), "Hidden Inventory",
                a("Lasso", "Whiplash", "Blindside", "Arrogance"), 2.65, 1.2);
        addBaseOnly("jjs_locust_guy", "Locust Guy", "JJS — Base Only",
                "An insect-like fighter with rapid movement and swarm pressure.", "Swarm",
                a("Clever", "Black Mucus", "Crushing Jaws", "Wing Throw"), "Directed Poison",
                a("Clever", "Black Mucus", "Crushing Jaws", "Wing Throw"), 2.35, 1.15);
        addBaseOnly("jjs_star_rage", "Star Rage", "JJS — Base Only",
                "A mass-control fighter with powerful close-range impacts.", "Mass buildup",
                a("Garuda Rebound", "Rising Rage", "Mass Breaker", "Garuda Stab"), "Unrestricted Density",
                a("Mass Buildup", "Rising Rage", "Mass Breaker", "Garuda Stab"), 2.7, 1.22);
        addBaseOnly("jjs_aspiring_mangaka", "Aspiring Mangaka", "JJS — Base Only",
                "A prediction-oriented fighter that rewards reading enemy movement.", "Foresight",
                a("Despair", "Shut Up!", "Eye Catching", "Sacrilege"), "Foresight",
                a("Clairvoyance", "Shut Up!", "Eye Catching", "Sacrilege"), 2.45, 1.14);
        addBaseOnly("jjs_lucky_coward", "Lucky Coward", "JJS — Base Only",
                "A trick fighter focused on surprise attacks and quick escapes.", "Escape route",
                a("Ambush", "Backstab", "Trip", "Cheap Shot"), "Jawbreaker",
                a("Helping Hand", "Backstab", "Trip", "Cheap Shot"), 2.4, 1.12);
        addBaseOnly("jjs_crow_charmer", "Crow Charmer", "JJS — Base Only",
                "A space-control fighter using aerial movement and bird formations.", "Aerial control",
                a("Impetus Updraft", "Circling", "Murmurate", "Bird Control"), "Bird Strike",
                a("Spatial Transference", "Circling", "Murmurate", "Bird Control"), 2.3, 1.18);
        addBaseOnly("jjs_black_death", "Black Death", "JJS — Base Only",
                "A swarm-based fighter using persistent area pressure.", "Swarm pressure",
                a("Festering Strikes", "Detach", "Chokehold", "Roach Swarm"), "Parthenogenesis",
                a("Earthen Insect Trance", "Detach", "Chokehold", "Roach Swarm"), 2.45, 1.18);
        addBaseOnly("jjs_sky_bender", "Sky Bender", "JJS — Base Only",
                "An aerial controller using distorted space and wind pressure.", "Air control",
                a("Blind Rage", "Sky Distortion", "Turbulence", "Thin Ice Breaker"), "Temper",
                a("Sky Veil", "Sky Distortion", "Turbulence", "Thin Ice Breaker"), 2.4, 1.18);
        addBaseOnly("jjs_strongest_history", "Strongest Of History", "JJS — Special",
                "A restricted high-power moveset based on devastating slashes.", "High output",
                a("Strong Dismantle", "Open Furnace", "Cleave Rush", "Kamutoke"), "Incomplete Shrine",
                a("Strong Dismantle", "Open Furnace", "Cleave Rush", "Kamutoke"), 3.0, 1.35);
        addBaseOnly("jjs_monkey_kid", "Monkey Kid", "JJS — Special",
                "A staff-based fighter with ranged extensions and fast approaches.", "Reach",
                a("Kamehameha", "Staff Uppercut", "Staff Extend", "Ki Spam"), "Monkey",
                a("Kamehameha", "Staff Uppercut", "Staff Extend", "Ki Spam"), 2.6, 1.25);
        add("jjs_cursed_child", "Cursed Child", "JJS — Special",
                "A volatile close-range fighter with alternate technique routes.", "Soul pressure",
                a("Onslaught", "Lethal Wound", "Bloody Mary", "Fight"), "Since When Were You in Control",
                a("Cursed Remedy", "Reset", "Atonement", "Seven Souls"), 2.7, 1.28);
        add("jjs_mokou", "Mokou", "JJS — Special",
                "A fire-themed fighter with aerial bursts and a revival-style ultimate.", "Immortal flame",
                a("Phoenix Maelstrom", "Aetherflare Talon", "Scorchrise", "Hexflare Charm"), "Immortal Blaze",
                a("Phoenix Maelstrom", "Aetherflare Talon", "Scorchrise", "Hexflare Charm"), 2.55, 1.22);
        addBaseOnly("jjs_super_tze", "Super TZE", "JJS — Special",
                "A high-speed energy fighter with lock-on and ranged pressure.", "Lock-on",
                a("Sonic Boom", "Super Punch", "Energy Volley", "Lock-On"), "Going Super",
                a("Sonic Boom", "Super Punch", "Energy Volley", "Lock-On"), 2.7, 1.24);
    }

    private CharacterRegistry() {}

    private static String[] a(String a, String b, String c, String d) {
        return new String[]{a, b, c, d};
    }

    private static void add(String id, String name, String origin, String description, String passive,
                            String[] abilities, String awakening, String[] awakened,
                            double m1Damage, double scale) {
        CHARACTERS.put(id, new CharacterDefinition(id, name, origin, description, passive,
                abilities, awakening, awakened, m1Damage, scale, 100, true));
    }

    private static void addBaseOnly(String id, String name, String origin, String description, String passive,
                                    String[] abilities, String awakening, String[] awakened,
                                    double m1Damage, double scale) {
        CHARACTERS.put(id, new CharacterDefinition(id, name, origin, description, passive,
                abilities, awakening, awakened, m1Damage, scale, 100, false));
    }

    public static CharacterDefinition get(String id) {
        return CHARACTERS.getOrDefault(id, CHARACTERS.get("tsb_strongest_hero"));
    }

    public static Collection<CharacterDefinition> all() {
        return CHARACTERS.values();
    }
}
