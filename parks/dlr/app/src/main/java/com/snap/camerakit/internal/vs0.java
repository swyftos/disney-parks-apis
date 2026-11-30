package com.snap.camerakit.internal;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vs0 implements rs4, il4 {
    public static final if5 n = u43.h(5400000L, 3300000L, 2000000L, 1300000L, 760000L);
    public static final if5 o = u43.h(1700000L, 820000L, 450000L, 180000L, 130000L);
    public static final if5 p = u43.h(2300000L, 1300000L, 1000000L, 820000L, 570000L);
    public static final if5 q = u43.h(3400000L, 2000000L, 1400000L, 1000000L, 620000L);
    public static final if5 r = u43.h(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);
    public static final if5 s = u43.h(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);
    public static vs0 t;
    public final wf a;
    public final ti4 b = new ti4();
    public final rv5 c;
    public final dn5 d;
    public final boolean e;
    public int f;
    public long g;
    public long h;
    public int i;
    public long j;
    public long k;
    public long l;
    public long m;

    public vs0(Context context, HashMap map, int i, dn5 dn5Var, boolean z) {
        x22 x22Var;
        this.a = wf.b(map);
        this.c = new rv5(i);
        this.d = dn5Var;
        this.e = z;
        if (context == null) {
            this.i = 0;
            this.l = a(0);
            return;
        }
        synchronized (x22.class) {
            try {
                if (x22.e == null) {
                    x22.e = new x22(context);
                }
                x22Var = x22.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iA = x22Var.a();
        this.i = iA;
        this.l = a(iA);
        x22Var.e(new j81() { // from class: com.snap.camerakit.internal.us0
            @Override // com.snap.camerakit.internal.j81
            public final void a(int i2) {
                this.a.c(i2);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int[] b(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 2083:
                if (str.equals("AD")) {
                    b = 0;
                }
                break;
            case 2084:
                if (str.equals("AE")) {
                    b = 1;
                }
                break;
            case 2085:
                if (str.equals("AF")) {
                    b = 2;
                }
                break;
            case 2086:
                if (str.equals("AG")) {
                    b = 3;
                }
                break;
            case 2088:
                if (str.equals("AI")) {
                    b = 4;
                }
                break;
            case 2091:
                if (str.equals("AL")) {
                    b = 5;
                }
                break;
            case 2092:
                if (str.equals("AM")) {
                    b = 6;
                }
                break;
            case 2094:
                if (str.equals("AO")) {
                    b = 7;
                }
                break;
            case 2096:
                if (str.equals("AQ")) {
                    b = 8;
                }
                break;
            case 2097:
                if (str.equals("AR")) {
                    b = 9;
                }
                break;
            case 2098:
                if (str.equals("AS")) {
                    b = 10;
                }
                break;
            case 2099:
                if (str.equals("AT")) {
                    b = 11;
                }
                break;
            case 2100:
                if (str.equals("AU")) {
                    b = 12;
                }
                break;
            case 2102:
                if (str.equals("AW")) {
                    b = 13;
                }
                break;
            case 2103:
                if (str.equals("AX")) {
                    b = 14;
                }
                break;
            case 2105:
                if (str.equals("AZ")) {
                    b = 15;
                }
                break;
            case 2111:
                if (str.equals("BA")) {
                    b = 16;
                }
                break;
            case 2112:
                if (str.equals("BB")) {
                    b = 17;
                }
                break;
            case 2114:
                if (str.equals("BD")) {
                    b = 18;
                }
                break;
            case 2115:
                if (str.equals("BE")) {
                    b = 19;
                }
                break;
            case 2116:
                if (str.equals("BF")) {
                    b = 20;
                }
                break;
            case 2117:
                if (str.equals("BG")) {
                    b = 21;
                }
                break;
            case 2118:
                if (str.equals("BH")) {
                    b = 22;
                }
                break;
            case 2119:
                if (str.equals("BI")) {
                    b = 23;
                }
                break;
            case 2120:
                if (str.equals("BJ")) {
                    b = 24;
                }
                break;
            case 2122:
                if (str.equals("BL")) {
                    b = 25;
                }
                break;
            case 2123:
                if (str.equals("BM")) {
                    b = 26;
                }
                break;
            case 2124:
                if (str.equals("BN")) {
                    b = 27;
                }
                break;
            case 2125:
                if (str.equals("BO")) {
                    b = 28;
                }
                break;
            case 2127:
                if (str.equals("BQ")) {
                    b = 29;
                }
                break;
            case 2128:
                if (str.equals("BR")) {
                    b = 30;
                }
                break;
            case 2129:
                if (str.equals("BS")) {
                    b = 31;
                }
                break;
            case 2130:
                if (str.equals("BT")) {
                    b = 32;
                }
                break;
            case 2133:
                if (str.equals("BW")) {
                    b = 33;
                }
                break;
            case 2135:
                if (str.equals("BY")) {
                    b = 34;
                }
                break;
            case 2136:
                if (str.equals("BZ")) {
                    b = 35;
                }
                break;
            case 2142:
                if (str.equals("CA")) {
                    b = 36;
                }
                break;
            case 2145:
                if (str.equals("CD")) {
                    b = 37;
                }
                break;
            case 2147:
                if (str.equals("CF")) {
                    b = 38;
                }
                break;
            case 2148:
                if (str.equals("CG")) {
                    b = 39;
                }
                break;
            case 2149:
                if (str.equals("CH")) {
                    b = 40;
                }
                break;
            case 2150:
                if (str.equals("CI")) {
                    b = 41;
                }
                break;
            case 2152:
                if (str.equals("CK")) {
                    b = 42;
                }
                break;
            case 2153:
                if (str.equals("CL")) {
                    b = 43;
                }
                break;
            case 2154:
                if (str.equals("CM")) {
                    b = 44;
                }
                break;
            case 2155:
                if (str.equals("CN")) {
                    b = 45;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    b = 46;
                }
                break;
            case 2159:
                if (str.equals("CR")) {
                    b = 47;
                }
                break;
            case 2162:
                if (str.equals("CU")) {
                    b = 48;
                }
                break;
            case 2163:
                if (str.equals("CV")) {
                    b = 49;
                }
                break;
            case 2164:
                if (str.equals("CW")) {
                    b = 50;
                }
                break;
            case 2165:
                if (str.equals("CX")) {
                    b = 51;
                }
                break;
            case 2166:
                if (str.equals("CY")) {
                    b = 52;
                }
                break;
            case 2167:
                if (str.equals("CZ")) {
                    b = 53;
                }
                break;
            case 2177:
                if (str.equals("DE")) {
                    b = 54;
                }
                break;
            case 2182:
                if (str.equals("DJ")) {
                    b = 55;
                }
                break;
            case 2183:
                if (str.equals("DK")) {
                    b = 56;
                }
                break;
            case 2185:
                if (str.equals("DM")) {
                    b = 57;
                }
                break;
            case 2187:
                if (str.equals("DO")) {
                    b = 58;
                }
                break;
            case 2198:
                if (str.equals("DZ")) {
                    b = 59;
                }
                break;
            case 2206:
                if (str.equals("EC")) {
                    b = 60;
                }
                break;
            case 2208:
                if (str.equals("EE")) {
                    b = Base64.padSymbol;
                }
                break;
            case 2210:
                if (str.equals("EG")) {
                    b = 62;
                }
                break;
            case 2221:
                if (str.equals("ER")) {
                    b = 63;
                }
                break;
            case 2222:
                if (str.equals("ES")) {
                    b = 64;
                }
                break;
            case 2223:
                if (str.equals("ET")) {
                    b = 65;
                }
                break;
            case 2243:
                if (str.equals("FI")) {
                    b = 66;
                }
                break;
            case 2244:
                if (str.equals("FJ")) {
                    b = 67;
                }
                break;
            case 2245:
                if (str.equals("FK")) {
                    b = 68;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    b = 69;
                }
                break;
            case 2249:
                if (str.equals("FO")) {
                    b = 70;
                }
                break;
            case 2252:
                if (str.equals("FR")) {
                    b = 71;
                }
                break;
            case 2266:
                if (str.equals("GA")) {
                    b = 72;
                }
                break;
            case 2267:
                if (str.equals("GB")) {
                    b = 73;
                }
                break;
            case 2269:
                if (str.equals("GD")) {
                    b = 74;
                }
                break;
            case 2270:
                if (str.equals("GE")) {
                    b = 75;
                }
                break;
            case 2271:
                if (str.equals("GF")) {
                    b = 76;
                }
                break;
            case 2272:
                if (str.equals("GG")) {
                    b = 77;
                }
                break;
            case 2273:
                if (str.equals("GH")) {
                    b = 78;
                }
                break;
            case 2274:
                if (str.equals("GI")) {
                    b = 79;
                }
                break;
            case 2277:
                if (str.equals("GL")) {
                    b = 80;
                }
                break;
            case 2278:
                if (str.equals("GM")) {
                    b = 81;
                }
                break;
            case 2279:
                if (str.equals("GN")) {
                    b = 82;
                }
                break;
            case 2281:
                if (str.equals("GP")) {
                    b = 83;
                }
                break;
            case 2282:
                if (str.equals("GQ")) {
                    b = 84;
                }
                break;
            case 2283:
                if (str.equals("GR")) {
                    b = 85;
                }
                break;
            case 2285:
                if (str.equals("GT")) {
                    b = 86;
                }
                break;
            case 2286:
                if (str.equals("GU")) {
                    b = 87;
                }
                break;
            case 2288:
                if (str.equals("GW")) {
                    b = 88;
                }
                break;
            case 2290:
                if (str.equals("GY")) {
                    b = 89;
                }
                break;
            case 2307:
                if (str.equals("HK")) {
                    b = 90;
                }
                break;
            case 2310:
                if (str.equals("HN")) {
                    b = 91;
                }
                break;
            case 2314:
                if (str.equals("HR")) {
                    b = 92;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    b = 93;
                }
                break;
            case 2317:
                if (str.equals("HU")) {
                    b = 94;
                }
                break;
            case 2331:
                if (str.equals("ID")) {
                    b = 95;
                }
                break;
            case 2332:
                if (str.equals("IE")) {
                    b = 96;
                }
                break;
            case 2339:
                if (str.equals("IL")) {
                    b = 97;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    b = 98;
                }
                break;
            case 2341:
                if (str.equals("IN")) {
                    b = 99;
                }
                break;
            case 2342:
                if (str.equals("IO")) {
                    b = 100;
                }
                break;
            case 2344:
                if (str.equals("IQ")) {
                    b = 101;
                }
                break;
            case 2345:
                if (str.equals("IR")) {
                    b = 102;
                }
                break;
            case 2346:
                if (str.equals("IS")) {
                    b = 103;
                }
                break;
            case 2347:
                if (str.equals("IT")) {
                    b = 104;
                }
                break;
            case 2363:
                if (str.equals("JE")) {
                    b = 105;
                }
                break;
            case 2371:
                if (str.equals("JM")) {
                    b = 106;
                }
                break;
            case 2373:
                if (str.equals("JO")) {
                    b = 107;
                }
                break;
            case 2374:
                if (str.equals("JP")) {
                    b = 108;
                }
                break;
            case 2394:
                if (str.equals("KE")) {
                    b = 109;
                }
                break;
            case 2396:
                if (str.equals("KG")) {
                    b = 110;
                }
                break;
            case 2397:
                if (str.equals("KH")) {
                    b = 111;
                }
                break;
            case 2398:
                if (str.equals("KI")) {
                    b = 112;
                }
                break;
            case 2402:
                if (str.equals("KM")) {
                    b = 113;
                }
                break;
            case 2405:
                if (str.equals("KP")) {
                    b = 114;
                }
                break;
            case 2407:
                if (str.equals("KR")) {
                    b = 115;
                }
                break;
            case 2412:
                if (str.equals("KW")) {
                    b = 116;
                }
                break;
            case 2414:
                if (str.equals("KY")) {
                    b = 117;
                }
                break;
            case 2415:
                if (str.equals("KZ")) {
                    b = 118;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b = 119;
                }
                break;
            case 2422:
                if (str.equals("LB")) {
                    b = 120;
                }
                break;
            case 2423:
                if (str.equals("LC")) {
                    b = 121;
                }
                break;
            case 2429:
                if (str.equals("LI")) {
                    b = 122;
                }
                break;
            case 2431:
                if (str.equals("LK")) {
                    b = 123;
                }
                break;
            case 2438:
                if (str.equals("LR")) {
                    b = 124;
                }
                break;
            case 2439:
                if (str.equals("LS")) {
                    b = 125;
                }
                break;
            case 2440:
                if (str.equals("LT")) {
                    b = 126;
                }
                break;
            case 2441:
                if (str.equals("LU")) {
                    b = ByteCompanionObject.MAX_VALUE;
                }
                break;
            case 2442:
                if (str.equals("LV")) {
                    b = ByteCompanionObject.MIN_VALUE;
                }
                break;
            case 2445:
                if (str.equals("LY")) {
                    b = 129;
                }
                break;
            case 2452:
                if (str.equals("MA")) {
                    b = 130;
                }
                break;
            case 2454:
                if (str.equals("MC")) {
                    b = 131;
                }
                break;
            case 2455:
                if (str.equals("MD")) {
                    b = 132;
                }
                break;
            case 2456:
                if (str.equals("ME")) {
                    b = 133;
                }
                break;
            case 2457:
                if (str.equals("MF")) {
                    b = 134;
                }
                break;
            case 2458:
                if (str.equals("MG")) {
                    b = 135;
                }
                break;
            case 2459:
                if (str.equals("MH")) {
                    b = 136;
                }
                break;
            case 2462:
                if (str.equals("MK")) {
                    b = 137;
                }
                break;
            case 2463:
                if (str.equals("ML")) {
                    b = 138;
                }
                break;
            case 2464:
                if (str.equals("MM")) {
                    b = 139;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    b = 140;
                }
                break;
            case 2466:
                if (str.equals("MO")) {
                    b = 141;
                }
                break;
            case 2467:
                if (str.equals("MP")) {
                    b = 142;
                }
                break;
            case 2468:
                if (str.equals("MQ")) {
                    b = 143;
                }
                break;
            case 2469:
                if (str.equals("MR")) {
                    b = 144;
                }
                break;
            case 2470:
                if (str.equals("MS")) {
                    b = 145;
                }
                break;
            case 2471:
                if (str.equals("MT")) {
                    b = 146;
                }
                break;
            case 2472:
                if (str.equals("MU")) {
                    b = 147;
                }
                break;
            case 2473:
                if (str.equals("MV")) {
                    b = 148;
                }
                break;
            case 2474:
                if (str.equals("MW")) {
                    b = 149;
                }
                break;
            case 2475:
                if (str.equals("MX")) {
                    b = 150;
                }
                break;
            case 2476:
                if (str.equals("MY")) {
                    b = 151;
                }
                break;
            case 2477:
                if (str.equals("MZ")) {
                    b = 152;
                }
                break;
            case 2483:
                if (str.equals("NA")) {
                    b = 153;
                }
                break;
            case 2485:
                if (str.equals("NC")) {
                    b = 154;
                }
                break;
            case 2487:
                if (str.equals("NE")) {
                    b = 155;
                }
                break;
            case 2489:
                if (str.equals("NG")) {
                    b = 156;
                }
                break;
            case 2491:
                if (str.equals("NI")) {
                    b = 157;
                }
                break;
            case 2494:
                if (str.equals("NL")) {
                    b = 158;
                }
                break;
            case 2497:
                if (str.equals("NO")) {
                    b = 159;
                }
                break;
            case 2498:
                if (str.equals("NP")) {
                    b = 160;
                }
                break;
            case 2500:
                if (str.equals("NR")) {
                    b = 161;
                }
                break;
            case 2503:
                if (str.equals("NU")) {
                    b = 162;
                }
                break;
            case 2508:
                if (str.equals("NZ")) {
                    b = 163;
                }
                break;
            case 2526:
                if (str.equals("OM")) {
                    b = 164;
                }
                break;
            case 2545:
                if (str.equals("PA")) {
                    b = 165;
                }
                break;
            case 2549:
                if (str.equals("PE")) {
                    b = 166;
                }
                break;
            case 2550:
                if (str.equals("PF")) {
                    b = 167;
                }
                break;
            case 2551:
                if (str.equals("PG")) {
                    b = 168;
                }
                break;
            case 2552:
                if (str.equals("PH")) {
                    b = 169;
                }
                break;
            case 2555:
                if (str.equals("PK")) {
                    b = 170;
                }
                break;
            case 2556:
                if (str.equals("PL")) {
                    b = 171;
                }
                break;
            case 2557:
                if (str.equals("PM")) {
                    b = 172;
                }
                break;
            case 2562:
                if (str.equals("PR")) {
                    b = 173;
                }
                break;
            case 2563:
                if (str.equals("PS")) {
                    b = 174;
                }
                break;
            case 2564:
                if (str.equals("PT")) {
                    b = 175;
                }
                break;
            case 2567:
                if (str.equals("PW")) {
                    b = 176;
                }
                break;
            case 2569:
                if (str.equals("PY")) {
                    b = 177;
                }
                break;
            case 2576:
                if (str.equals("QA")) {
                    b = 178;
                }
                break;
            case 2611:
                if (str.equals("RE")) {
                    b = 179;
                }
                break;
            case 2621:
                if (str.equals("RO")) {
                    b = 180;
                }
                break;
            case 2625:
                if (str.equals("RS")) {
                    b = 181;
                }
                break;
            case 2627:
                if (str.equals("RU")) {
                    b = 182;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    b = 183;
                }
                break;
            case 2638:
                if (str.equals("SA")) {
                    b = 184;
                }
                break;
            case 2639:
                if (str.equals("SB")) {
                    b = 185;
                }
                break;
            case 2640:
                if (str.equals("SC")) {
                    b = 186;
                }
                break;
            case 2641:
                if (str.equals("SD")) {
                    b = 187;
                }
                break;
            case 2642:
                if (str.equals("SE")) {
                    b = 188;
                }
                break;
            case 2644:
                if (str.equals("SG")) {
                    b = 189;
                }
                break;
            case 2645:
                if (str.equals("SH")) {
                    b = 190;
                }
                break;
            case 2646:
                if (str.equals("SI")) {
                    b = 191;
                }
                break;
            case 2647:
                if (str.equals("SJ")) {
                    b = 192;
                }
                break;
            case 2648:
                if (str.equals("SK")) {
                    b = 193;
                }
                break;
            case 2649:
                if (str.equals("SL")) {
                    b = 194;
                }
                break;
            case 2650:
                if (str.equals("SM")) {
                    b = 195;
                }
                break;
            case 2651:
                if (str.equals("SN")) {
                    b = 196;
                }
                break;
            case 2652:
                if (str.equals("SO")) {
                    b = 197;
                }
                break;
            case 2655:
                if (str.equals("SR")) {
                    b = 198;
                }
                break;
            case 2656:
                if (str.equals("SS")) {
                    b = 199;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    b = 200;
                }
                break;
            case 2659:
                if (str.equals("SV")) {
                    b = 201;
                }
                break;
            case 2661:
                if (str.equals("SX")) {
                    b = 202;
                }
                break;
            case 2662:
                if (str.equals("SY")) {
                    b = 203;
                }
                break;
            case 2663:
                if (str.equals("SZ")) {
                    b = 204;
                }
                break;
            case 2671:
                if (str.equals("TC")) {
                    b = 205;
                }
                break;
            case 2672:
                if (str.equals("TD")) {
                    b = 206;
                }
                break;
            case 2675:
                if (str.equals("TG")) {
                    b = 207;
                }
                break;
            case 2676:
                if (str.equals("TH")) {
                    b = 208;
                }
                break;
            case 2678:
                if (str.equals("TJ")) {
                    b = 209;
                }
                break;
            case 2680:
                if (str.equals("TL")) {
                    b = 210;
                }
                break;
            case 2681:
                if (str.equals("TM")) {
                    b = 211;
                }
                break;
            case 2682:
                if (str.equals("TN")) {
                    b = 212;
                }
                break;
            case 2683:
                if (str.equals("TO")) {
                    b = 213;
                }
                break;
            case 2686:
                if (str.equals("TR")) {
                    b = 214;
                }
                break;
            case 2688:
                if (str.equals("TT")) {
                    b = 215;
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    b = 216;
                }
                break;
            case 2691:
                if (str.equals("TW")) {
                    b = 217;
                }
                break;
            case 2694:
                if (str.equals("TZ")) {
                    b = 218;
                }
                break;
            case 2700:
                if (str.equals("UA")) {
                    b = 219;
                }
                break;
            case 2706:
                if (str.equals("UG")) {
                    b = 220;
                }
                break;
            case 2718:
                if (str.equals("US")) {
                    b = 221;
                }
                break;
            case 2724:
                if (str.equals("UY")) {
                    b = 222;
                }
                break;
            case 2725:
                if (str.equals("UZ")) {
                    b = 223;
                }
                break;
            case 2733:
                if (str.equals("VC")) {
                    b = 224;
                }
                break;
            case 2735:
                if (str.equals("VE")) {
                    b = 225;
                }
                break;
            case 2737:
                if (str.equals("VG")) {
                    b = 226;
                }
                break;
            case 2739:
                if (str.equals("VI")) {
                    b = 227;
                }
                break;
            case 2744:
                if (str.equals("VN")) {
                    b = 228;
                }
                break;
            case 2751:
                if (str.equals("VU")) {
                    b = 229;
                }
                break;
            case 2767:
                if (str.equals("WF")) {
                    b = 230;
                }
                break;
            case 2780:
                if (str.equals("WS")) {
                    b = 231;
                }
                break;
            case 2803:
                if (str.equals("XK")) {
                    b = 232;
                }
                break;
            case 2828:
                if (str.equals("YE")) {
                    b = 233;
                }
                break;
            case 2843:
                if (str.equals("YT")) {
                    b = 234;
                }
                break;
            case 2855:
                if (str.equals("ZA")) {
                    b = 235;
                }
                break;
            case 2867:
                if (str.equals("ZM")) {
                    b = 236;
                }
                break;
            case 2877:
                if (str.equals("ZW")) {
                    b = 237;
                }
                break;
        }
        switch (b) {
            case 0:
            case 26:
            case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
            case n36.STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER /* 121 */:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 4, 4, 3, 2};
            case 2:
            case 93:
            case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
            case n36.PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER /* 187 */:
            case n36.BITMOJI_APP_FRIEND_PICKER_DISMISS_FIELD_NUMBER /* 196 */:
            case n36.BITMOJI_APP_KEYBOARD_OPEN_EMOJI_PICKER_FIELD_NUMBER /* 206 */:
            case n36.PUSH_NOTIFICATION_ACCEPTED_IN_MESH_FIELD_NUMBER /* 225 */:
            case n36.CAMERA_KIT_EXCEPTION_FIELD_NUMBER /* 233 */:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 3:
                return new int[]{2, 3, 1, 2, 2, 2};
            case 4:
            case 25:
            case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
            case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
            case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
            case n36.MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER /* 145 */:
            case n36.VERIFY_KIT_EVENT_FIELD_NUMBER /* 224 */:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 5:
            case 16:
            case n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER /* 117 */:
                return new int[]{1, 2, 0, 1, 2, 2};
            case 6:
                return new int[]{2, 3, 2, 4, 2, 2};
            case 7:
            case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 8:
            case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
            case pf4.EVENT_DATA_FIELD_NUMBER /* 100 */:
            case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
            case n36.PUSH_NOTIFICATION_RECEIVED_IN_MESH_FIELD_NUMBER /* 190 */:
            case n36.BITMOJI_APP_FRIEND_PICKER_FRIEND_SELECT_FIELD_NUMBER /* 199 */:
            case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER /* 216 */:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 4, 1, 1, 2, 2};
            case 10:
                return new int[]{2, 2, 2, 3, 2, 2};
            case 11:
            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
            case 103:
            case n36.PUSH_NOTIFICATION_FAILURE_IN_P_N_S_FIELD_NUMBER /* 188 */:
            case n36.BITMOJI_APP_KEYBOARD_SEND_TEXT_FIELD_NUMBER /* 193 */:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 1, 0, 1, 2, 2};
            case 13:
            case 87:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 14:
            case n36.SEARCH_REQUEST_SERVER_FIELD_NUMBER /* 79 */:
            case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
            case n36.BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER /* 142 */:
            case n36.BITMOJI_APP_AVATAR_BUILDER_SELFIE_ACTION_FIELD_NUMBER /* 172 */:
            case n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER /* 192 */:
            case n36.BITMOJI_APP_SHOP_CONFIRM_CUSTOMIZATIONS_FIELD_NUMBER /* 195 */:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                return new int[]{3, 2, 4, 4, 2, 2};
            case 17:
            case n36.FIND_FRIENDS_EVENT_FIELD_NUMBER /* 70 */:
            case n36.BITMOJI_KIT_PREVIEW_ICON_CHANGE_FIELD_NUMBER /* 77 */:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 18:
            case n36.MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER /* 151 */:
                return new int[]{2, 1, 3, 3, 2, 2};
            case 19:
                return new int[]{0, 0, 3, 3, 2, 2};
            case 20:
                return new int[]{4, 3, 4, 3, 2, 2};
            case 21:
            case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
            case n36.PUSH_NOTIFICATION_SUCCESS_IN_MESH_FIELD_NUMBER /* 191 */:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 2, 2, 4, 4, 2};
            case 23:
            case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
            case n36.LENSSTUDIO_RESOURCE_EXTERNALEDITOR_FIELD_NUMBER /* 203 */:
            case n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER /* 210 */:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 27:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 28:
                return new int[]{1, 3, 3, 2, 2, 2};
            case 29:
                return new int[]{1, 2, 2, 0, 2, 2};
            case 30:
            case n36.BITMOJI_APP_FRIEND_PERMISSIONS_OPEN_FIELD_NUMBER /* 198 */:
                return new int[]{2, 3, 2, 2, 2, 2};
            case 31:
                return new int[]{4, 2, 2, 3, 2, 2};
            case 32:
                return new int[]{3, 1, 3, 2, 2, 2};
            case 33:
            case 89:
                return new int[]{3, 4, 1, 0, 2, 2};
            case 34:
                return new int[]{0, 1, 1, 3, 2, 2};
            case 35:
                return new int[]{2, 4, 2, 2, 2, 2};
            case 36:
                return new int[]{0, 2, 1, 2, 4, 1};
            case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                return new int[]{4, 2, 3, 1, 2, 2};
            case 38:
                return new int[]{4, 2, 3, 2, 2, 2};
            case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
            case n36.MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER /* 150 */:
                return new int[]{2, 4, 3, 4, 2, 2};
            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                return new int[]{3, 3, 3, 4, 2, 2};
            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                return new int[]{2, 2, 2, 1, 2, 2};
            case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
            case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_EXIT_FIELD_NUMBER /* 171 */:
            case n36.BITMOJI_APP_NOTIFICATION_EVENT_FIELD_NUMBER /* 221 */:
                return new int[]{1, 1, 2, 2, 3, 2};
            case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                return new int[]{2, 0, 2, 2, 3, 1};
            case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                return new int[]{2, 2, 4, 2, 2, 2};
            case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                return new int[]{2, 2, 4, 4, 2, 2};
            case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
            case n36.MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER /* 168 */:
                return new int[]{4, 4, 3, 2, 2, 2};
            case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                return new int[]{2, 3, 1, 0, 2, 2};
            case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                return new int[]{2, 2, 0, 0, 2, 2};
            case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                return new int[]{1, 0, 0, 0, 1, 2};
            case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                return new int[]{0, 0, 2, 2, 1, 2};
            case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                return new int[]{4, 1, 4, 4, 2, 2};
            case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                return new int[]{0, 0, 1, 0, 0, 2};
            case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
            case pf4.USER_GUID_FIELD_NUMBER /* 106 */:
                return new int[]{3, 4, 4, 4, 2, 2};
            case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                return new int[]{2, 4, 2, 1, 2, 2};
            case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
            case n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER /* 126 */:
            case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                return new int[]{0, 0, 0, 0, 2, 2};
            case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                return new int[]{3, 4, 2, 3, 2, 2};
            case 64:
            case 96:
                return new int[]{0, 1, 1, 1, 2, 2};
            case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                return new int[]{4, 4, 3, 1, 2, 2};
            case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                return new int[]{0, 0, 0, 1, 0, 2};
            case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                return new int[]{3, 1, 3, 3, 2, 2};
            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
            case pf4.APP_TYPE_FIELD_NUMBER /* 114 */:
            case 130:
            case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
            case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER /* 200 */:
                return new int[]{3, 2, 2, 2, 2, 2};
            case n36.CAMPAIGN_PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 69 */:
                return new int[]{3, 2, 4, 2, 2, 2};
            case n36.SPECTACLES_FILE_TRANSFER_SERVER_FIELD_NUMBER /* 71 */:
                return new int[]{1, 1, 2, 1, 1, 1};
            case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                return new int[]{2, 3, 1, 1, 2, 2};
            case n36.BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER /* 73 */:
                return new int[]{0, 0, 1, 1, 2, 3};
            case n36.FRIEND_ACTION_EVENT_FIELD_NUMBER /* 75 */:
                return new int[]{1, 1, 1, 3, 2, 2};
            case n36.KIT_HEARTBEAT_FIELD_NUMBER /* 76 */:
            case n36.BITMOJI_APP_SHARE_FIELD_NUMBER /* 83 */:
            case n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER /* 143 */:
                return new int[]{2, 1, 2, 3, 2, 2};
            case n36.SUGGESTED_FRIEND_EVENT_FIELD_NUMBER /* 78 */:
                return new int[]{3, 2, 3, 2, 2, 2};
            case n36.FRIEND_STORIES_RANKING_USER_FEATURES_FIELD_NUMBER /* 81 */:
            case n36.BITMOJI_APP_ACCOUNT_PHONE_EVENT_FIELD_NUMBER /* 230 */:
                return new int[]{4, 2, 2, 4, 2, 2};
            case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                return new int[]{4, 3, 4, 2, 2, 2};
            case n36.BITMOJI_APP_STICKER_SEARCH_FIELD_NUMBER /* 84 */:
                return new int[]{4, 2, 3, 4, 2, 2};
            case 85:
            case 92:
            case n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER /* 132 */:
            case n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER /* 137 */:
            case n36.MERLIN_AUTH_EVENT_FIELD_NUMBER /* 181 */:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 86:
                return new int[]{2, 3, 2, 1, 2, 2};
            case 88:
            case n36.REGISTRATION_SERVER_DNU_FIELD_NUMBER /* 218 */:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 2, 3, 2, 0};
            case 91:
            case n36.SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER /* 170 */:
            case n36.BITMOJI_APP_KEYBOARD_EMOJI_SELECT_FIELD_NUMBER /* 197 */:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 94:
                return new int[]{0, 0, 0, 1, 3, 2};
            case 95:
                return new int[]{3, 2, 3, 3, 3, 2};
            case 97:
                return new int[]{1, 1, 2, 3, 4, 2};
            case 98:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 99:
                return new int[]{1, 1, 3, 2, 4, 3};
            case 101:
            case n36.BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER /* 220 */:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 102:
                return new int[]{3, 0, 1, 1, 3, 0};
            case 104:
                return new int[]{0, 1, 0, 1, 1, 2};
            case n36.STORY_EDIT_MOB_STORY_FIELD_NUMBER /* 105 */:
                return new int[]{3, 2, 1, 2, 2, 2};
            case 107:
            case n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER /* 133 */:
                return new int[]{1, 0, 0, 1, 2, 2};
            case 108:
                return new int[]{0, 1, 0, 1, 1, 1};
            case pf4.COLLECTION_FIELD_NUMBER /* 109 */:
                return new int[]{3, 3, 2, 2, 2, 2};
            case n36.STORY_LEAVE_MOB_STORY_FIELD_NUMBER /* 110 */:
                return new int[]{2, 1, 1, 1, 2, 2};
            case pf4.SERVICE_ID_FIELD_NUMBER /* 111 */:
                return new int[]{1, 1, 4, 2, 2, 2};
            case 112:
            case n36.STORY_DELETE_STORY_FIELD_NUMBER /* 113 */:
            case n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER /* 129 */:
            case n36.BITMOJI_APP_CONTENT_PROVIDER_EVENT_FIELD_NUMBER /* 185 */:
                return new int[]{4, 2, 4, 3, 2, 2};
            case 115:
                return new int[]{0, 0, 1, 3, 4, 4};
            case 116:
                return new int[]{1, 1, 0, 0, 0, 2};
            case 118:
                return new int[]{1, 1, 2, 2, 2, 2};
            case n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER /* 119 */:
            case n36.BITMOJI_APP_STICKER_IMPRESSION_FIELD_NUMBER /* 222 */:
                return new int[]{2, 2, 1, 2, 2, 2};
            case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                return new int[]{3, 2, 1, 4, 2, 2};
            case n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 123 */:
                return new int[]{3, 1, 3, 4, 4, 2};
            case n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER /* 124 */:
                return new int[]{3, 4, 4, 3, 2, 2};
            case n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER /* 125 */:
                return new int[]{3, 3, 4, 3, 2, 2};
            case n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER /* 127 */:
                return new int[]{1, 0, 2, 2, 2, 2};
            case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                return new int[]{0, 2, 2, 0, 2, 2};
            case n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER /* 134 */:
                return new int[]{1, 2, 1, 0, 2, 2};
            case n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER /* 135 */:
                return new int[]{3, 4, 2, 2, 2, 2};
            case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                return new int[]{3, 2, 2, 4, 2, 2};
            case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                return new int[]{4, 3, 3, 1, 2, 2};
            case n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER /* 139 */:
                return new int[]{2, 4, 3, 3, 2, 2};
            case n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER /* 140 */:
                return new int[]{2, 0, 1, 2, 2, 2};
            case n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER /* 141 */:
                return new int[]{0, 2, 4, 4, 2, 2};
            case n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 144 */:
                return new int[]{4, 1, 3, 4, 2, 2};
            case n36.BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER /* 147 */:
                return new int[]{3, 1, 1, 2, 2, 2};
            case n36.MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER /* 148 */:
                return new int[]{3, 4, 1, 4, 2, 2};
            case n36.BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER /* 149 */:
                return new int[]{4, 2, 1, 0, 2, 2};
            case n36.MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER /* 153 */:
                return new int[]{4, 3, 2, 2, 2, 2};
            case n36.MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER /* 156 */:
                return new int[]{3, 4, 1, 1, 2, 2};
            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER /* 157 */:
                return new int[]{2, 3, 4, 3, 2, 2};
            case n36.BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER /* 158 */:
                return new int[]{0, 0, 3, 2, 0, 4};
            case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                return new int[]{0, 0, 2, 0, 0, 2};
            case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                return new int[]{2, 1, 4, 3, 2, 2};
            case n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER /* 161 */:
                return new int[]{3, 2, 2, 0, 2, 2};
            case n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 163 */:
                return new int[]{1, 0, 1, 2, 4, 2};
            case n36.BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER /* 164 */:
                return new int[]{2, 3, 1, 3, 4, 2};
            case n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER /* 165 */:
                return new int[]{1, 3, 3, 3, 2, 2};
            case n36.MERLIN_AUTH_EMAIL_CODE_SUBMIT_FIELD_NUMBER /* 166 */:
                return new int[]{2, 3, 4, 4, 4, 2};
            case n36.BITMOJI_APP_S_C_LOGIN_MONO_USER_LOGIN_SUCCESS_FIELD_NUMBER /* 167 */:
                return new int[]{2, 3, 3, 1, 2, 2};
            case n36.MERLIN_AUTH_CHECK_EMAIL_PAGE_VIEW_FIELD_NUMBER /* 169 */:
                return new int[]{2, 2, 3, 3, 3, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_SELECT_FIELD_NUMBER /* 173 */:
                return new int[]{2, 3, 2, 2, 3, 3};
            case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_LAUNCH_FIELD_NUMBER /* 174 */:
                return new int[]{3, 4, 1, 2, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_VIEW_FIELD_NUMBER /* 175 */:
                return new int[]{0, 1, 0, 0, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                return new int[]{2, 2, 4, 1, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_MIRROR_PREDICT_FIELD_NUMBER /* 177 */:
                return new int[]{2, 2, 3, 2, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FIELD_NUMBER /* 178 */:
                return new int[]{2, 4, 2, 4, 4, 2};
            case n36.BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER /* 179 */:
                return new int[]{1, 1, 1, 2, 2, 2};
            case n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER /* 180 */:
                return new int[]{0, 0, 1, 1, 1, 2};
            case n36.BITMOJI_APP_PERCEIVED_OPEN_FIELD_NUMBER /* 182 */:
                return new int[]{0, 0, 0, 1, 2, 2};
            case n36.BITMOJI_APP_DOWNLOAD_LATENCY_FIELD_NUMBER /* 183 */:
                return new int[]{3, 4, 3, 0, 2, 2};
            case n36.BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER /* 184 */:
            case n36.BITMOJI_APP_FRIEND_PERMISSIONS_ACCEPT_FIELD_NUMBER /* 212 */:
            case 226:
                return new int[]{2, 2, 1, 1, 2, 2};
            case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                return new int[]{4, 3, 0, 2, 2, 2};
            case n36.PUSH_NOTIFICATION_FAILURE_IN_MESH_FIELD_NUMBER /* 189 */:
                return new int[]{1, 1, 2, 3, 1, 4};
            case n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER /* 194 */:
                return new int[]{4, 3, 4, 1, 2, 2};
            case n36.BITMOJI_APP_KEYBOARD_ENABLE_FULL_ACCESS_FIELD_NUMBER /* 201 */:
                return new int[]{2, 2, 3, 3, 2, 2};
            case n36.BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER /* 202 */:
            case n36.BITMOJI_APP_KEYBOARD_ONBOARDING_PAGE_EVENT_FIELD_NUMBER /* 205 */:
                return new int[]{2, 2, 1, 0, 2, 2};
            case n36.BITMOJI_APP_NAVIGATION_BUTTON_TAP_FIELD_NUMBER /* 204 */:
                return new int[]{4, 3, 2, 4, 2, 2};
            case n36.BITMOJI_APP_SHOP_PRODUCT_SELECT_FIELD_NUMBER /* 207 */:
                return new int[]{3, 3, 2, 0, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER /* 208 */:
                return new int[]{0, 3, 2, 3, 3, 0};
            case n36.BITMOJI_APP_FRIEND_PICKER_ADD_FRIENDS_TAP_FIELD_NUMBER /* 209 */:
                return new int[]{4, 2, 4, 4, 2, 2};
            case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER /* 211 */:
                return new int[]{4, 2, 4, 2, 2, 2};
            case n36.LENSSTUDIO_PANEL_OPEN_FIELD_NUMBER /* 213 */:
                return new int[]{4, 2, 3, 3, 2, 2};
            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 214 */:
                return new int[]{1, 1, 0, 1, 2, 2};
            case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER /* 215 */:
                return new int[]{1, 4, 1, 1, 2, 2};
            case n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER /* 217 */:
                return new int[]{0, 0, 0, 0, 0, 0};
            case n36.REGISTRATION_SERVER_CREATE_ACCOUNT_FIELD_NUMBER /* 219 */:
                return new int[]{0, 3, 1, 1, 2, 2};
            case n36.AB_USER_TRIGGER_FAKE_FIELD_NUMBER /* 223 */:
                return new int[]{2, 2, 3, 4, 2, 2};
            case n36.PUSH_NOTIFICATION_STARTED_IN_MESH_FIELD_NUMBER /* 227 */:
                return new int[]{1, 2, 1, 3, 2, 2};
            case n36.SERVER_OUTBOUND_MESSAGE_FIELD_NUMBER /* 228 */:
                return new int[]{0, 3, 3, 4, 2, 2};
            case n36.SERVER_INBOUND_MESSAGE_FIELD_NUMBER /* 229 */:
                return new int[]{4, 2, 2, 1, 2, 2};
            case n36.BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER /* 231 */:
                return new int[]{3, 1, 2, 1, 2, 2};
            case n36.SKATE_EVENT_FIELD_NUMBER /* 232 */:
                return new int[]{1, 1, 1, 1, 2, 2};
            case n36.CAMERA_KIT_LENS_SPIN_FIELD_NUMBER /* 234 */:
                return new int[]{4, 1, 1, 1, 2, 2};
            case n36.CAMERA_KIT_ASSET_DOWNLOAD_FIELD_NUMBER /* 235 */:
                return new int[]{3, 3, 1, 1, 1, 2};
            case n36.CAMERA_KIT_POSSIBLE_LENS_CRASH_FIELD_NUMBER /* 236 */:
                return new int[]{3, 3, 4, 2, 2, 2};
            case n36.CAMERA_KIT_SNAP_CREATE_FIELD_NUMBER /* 237 */:
                return new int[]{3, 2, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    public final long a(int i) {
        Long l = (Long) this.a.get(Integer.valueOf(i));
        if (l == null) {
            l = (Long) this.a.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final synchronized void c(int i) {
        int i2 = this.i;
        if (i2 == 0 || this.e) {
            if (i2 == i) {
                return;
            }
            this.i = i;
            if (i != 1 && i != 0 && i != 8) {
                this.l = a(i);
                this.d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i3 = this.f > 0 ? (int) (jElapsedRealtime - this.g) : 0;
                long j = this.h;
                long j2 = this.l;
                if (i3 != 0 || j != 0 || j2 != this.m) {
                    this.m = j2;
                    this.b.a(i3, j, j2);
                }
                this.g = jElapsedRealtime;
                this.h = 0L;
                this.k = 0L;
                this.j = 0L;
                rv5 rv5Var = this.c;
                rv5Var.b.clear();
                rv5Var.d = -1;
                rv5Var.e = 0;
                rv5Var.f = 0;
            }
        }
    }
}
