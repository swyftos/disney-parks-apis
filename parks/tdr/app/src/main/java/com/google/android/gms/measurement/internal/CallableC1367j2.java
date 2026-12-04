package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.C1002t1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1016v1;
import com.google.android.gms.internal.measurement.C1023w1;
import com.google.android.gms.internal.measurement.C1030x1;
import com.google.android.gms.internal.measurement.C1037y1;
import com.google.android.gms.internal.measurement.n6;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class CallableC1367j2 implements Callable {
    final /* synthetic */ C1423v a;
    final /* synthetic */ String b;
    final /* synthetic */ zzgw c;

    CallableC1367j2(zzgw zzgwVar, C1423v c1423v, String str) {
        this.c = zzgwVar;
        this.a = c1423v;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x030d A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0332 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0348 A[LOOP:1: B:103:0x032c->B:108:0x0348, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0370 A[Catch: all -> 0x00a3, LOOP:2: B:111:0x036a->B:113:0x0370, LOOP_END, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0409 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x042f A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0465 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x04b1 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0519 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x052f A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x053a A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x053e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0540 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0558 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x0596 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0206 A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0245 A[Catch: all -> 0x00a3, SecurityException -> 0x0263, TryCatch #0 {SecurityException -> 0x0263, blocks: (B:71:0x023d, B:73:0x0245, B:75:0x024b), top: B:157:0x023d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0270 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0295 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ab A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02af  */
    /* JADX WARN: Code duplicated, block: B:98:0x0300 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:13:0x007c, B:15:0x0088, B:20:0x00a6, B:22:0x00ac, B:25:0x00c7, B:27:0x00de, B:28:0x00e5, B:30:0x00ef, B:31:0x00fc, B:33:0x0106, B:34:0x0113, B:36:0x011e, B:37:0x0126, B:39:0x0142, B:43:0x014f, B:45:0x0164, B:47:0x0174, B:49:0x017c, B:51:0x0182, B:52:0x0185, B:54:0x0194, B:56:0x01a2, B:58:0x01a8, B:60:0x01bc, B:62:0x01c6, B:63:0x01d7, B:65:0x01db, B:67:0x01e6, B:70:0x0206, B:71:0x023d, B:73:0x0245, B:75:0x024b, B:79:0x0266, B:81:0x0270, B:82:0x027d, B:83:0x028f, B:85:0x0295, B:91:0x02ab, B:96:0x02dd, B:98:0x0300, B:100:0x030d, B:102:0x0319, B:103:0x032c, B:105:0x0332, B:107:0x0344, B:109:0x034a, B:110:0x0364, B:111:0x036a, B:113:0x0370, B:114:0x03a6, B:116:0x0409, B:117:0x0421, B:119:0x042f, B:122:0x0477, B:123:0x04ab, B:125:0x04b1, B:127:0x04c4, B:128:0x04d1, B:130:0x0519, B:131:0x0527, B:133:0x052f, B:134:0x0532, B:136:0x053a, B:139:0x0543, B:142:0x055a, B:143:0x055d, B:145:0x0596, B:146:0x059f, B:138:0x0540, B:121:0x0465, B:95:0x02b3, B:152:0x05fa, B:40:0x0146, B:42:0x014c), top: B:159:0x007c, inners: #0, #2 }] */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        byte[] bArr;
        m4 m4Var;
        String strD0;
        List listC0;
        Iterator it;
        r4 r4Var;
        List list;
        o4 o4VarG0;
        com.google.android.gms.internal.measurement.O1[] o1Arr;
        Bundle bundle;
        r rVarV;
        Bundle bundle2;
        C1406r2 c1406r2;
        com.google.android.gms.internal.measurement.E1 e1;
        String str;
        r rVarC;
        long j;
        C1399q c1399q;
        C1002t1 c1002t1A;
        C1408s c1408s;
        long jX;
        long jZ;
        String strB;
        C1030x1 c1030x1A;
        Object objB0;
        String strD1;
        Iterator it2;
        this.c.f.e();
        Y2 y2D0 = this.c.f.d0();
        C1423v c1423v = this.a;
        String str2 = this.b;
        y2D0.h();
        W1.t();
        C0819m.l(c1423v);
        C0819m.f(str2);
        if (!y2D0.a.z().B(str2, C1366j1.U)) {
            y2D0.a.b().q().b("Generating ScionPayload disabled. packageName", str2);
            return new byte[0];
        }
        if (!"_iap".equals(c1423v.a) && !"_iapx".equals(c1423v.a)) {
            y2D0.a.b().q().c("Generating a payload for this event is not available. package_name, event_name", str2, c1423v.a);
            return null;
        }
        com.google.android.gms.internal.measurement.B1 b1W = com.google.android.gms.internal.measurement.D1.w();
        y2D0.b.W().e0();
        try {
            C1406r2 c1406r2R = y2D0.b.W().R(str2);
            if (c1406r2R == null) {
                y2D0.a.b().q().b("Log and bundle not available. package_name", str2);
                byte[] bArr2 = new byte[0];
                y2D0.b.W().f0();
                return bArr2;
            }
            if (!c1406r2R.J()) {
                y2D0.a.b().q().b("Log and bundle disabled. package_name", str2);
                byte[] bArr3 = new byte[0];
                y2D0.b.W().f0();
                return bArr3;
            }
            com.google.android.gms.internal.measurement.E1 e1L1 = com.google.android.gms.internal.measurement.F1.L1();
            e1L1.g0(1);
            e1L1.b0("android");
            if (!TextUtils.isEmpty(c1406r2R.d0())) {
                e1L1.y(c1406r2R.d0());
            }
            if (!TextUtils.isEmpty(c1406r2R.f0())) {
                e1L1.A((String) C0819m.l(c1406r2R.f0()));
            }
            if (!TextUtils.isEmpty(c1406r2R.g0())) {
                e1L1.B((String) C0819m.l(c1406r2R.g0()));
            }
            if (c1406r2R.L() != -2147483648L) {
                e1L1.C((int) c1406r2R.L());
            }
            e1L1.X(c1406r2R.W());
            e1L1.M(c1406r2R.U());
            String strI0 = c1406r2R.i0();
            String strB0 = c1406r2R.b0();
            if (!TextUtils.isEmpty(strI0)) {
                e1L1.W(strI0);
            } else if (!TextUtils.isEmpty(strB0)) {
                e1L1.x(strB0);
            }
            C0755b c0755bV = y2D0.b.V(str2);
            e1L1.J(c1406r2R.T());
            if (y2D0.a.o() && y2D0.a.z().C(e1L1.s0()) && c0755bV.i(EnumC0754a.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                e1L1.L(null);
            }
            e1L1.I(c0755bV.h());
            if (!c0755bV.i(EnumC0754a.AD_STORAGE) || (y2D0.a.z().B(null, C1366j1.l0) && !c1406r2R.I())) {
                y2D0.a.A().k();
                e1L1.K(Build.MODEL);
                y2D0.a.A().k();
                e1L1.a0(Build.VERSION.RELEASE);
                e1L1.m0((int) y2D0.a.A().p());
                e1L1.q0(y2D0.a.A().q());
                try {
                    if (c0755bV.i(EnumC0754a.ANALYTICS_STORAGE) && c1406r2R.e0() != null) {
                        e1L1.z(Y2.e((String) C0819m.l(c1406r2R.e0()), Long.toString(c1423v.d)));
                    }
                    if (!TextUtils.isEmpty(c1406r2R.h0())) {
                        e1L1.V((String) C0819m.l(c1406r2R.h0()));
                    }
                    strD0 = c1406r2R.d0();
                    listC0 = y2D0.b.W().c0(strD0);
                    it = listC0.iterator();
                    do {
                        if (!it.hasNext()) {
                            r4Var = null;
                            break;
                        }
                        r4Var = (r4) it.next();
                    } while (!"_lte".equals(r4Var.c));
                    if (r4Var != null || r4Var.e == null) {
                        list = listC0;
                        r4 r4Var2 = new r4(strD0, "auto", "_lte", y2D0.a.c().a(), 0L);
                        list.add(r4Var2);
                        y2D0.b.W().x(r4Var2);
                    } else {
                        list = listC0;
                    }
                    o4VarG0 = y2D0.b.g0();
                    o4VarG0.a.b().v().a("Checking account type status for ad personalization signals");
                    if (o4VarG0.a.A().s()) {
                        strD1 = c1406r2R.d0();
                        C0819m.l(strD1);
                        if (c1406r2R.I() && o4VarG0.b.a0().B(strD1)) {
                            o4VarG0.a.b().q().a("Turning off ad personalization due to account type");
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if ("_npa".equals(((r4) it2.next()).c)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            list.add(new r4(strD1, "auto", "_npa", o4VarG0.a.c().a(), 1L));
                        }
                    }
                    o1Arr = new com.google.android.gms.internal.measurement.O1[list.size()];
                    for (int i = 0; i < list.size(); i++) {
                        com.google.android.gms.internal.measurement.N1 n1Z = com.google.android.gms.internal.measurement.O1.z();
                        n1Z.A(((r4) list.get(i)).c);
                        n1Z.B(((r4) list.get(i)).d);
                        y2D0.b.g0().K(n1Z, ((r4) list.get(i)).e);
                        o1Arr[i] = (com.google.android.gms.internal.measurement.O1) n1Z.s();
                    }
                    e1L1.F0(Arrays.asList(o1Arr));
                    C1415t1 c1415t1B = C1415t1.b(c1423v);
                    y2D0.a.N().z(c1415t1B.d, y2D0.b.W().Q(str2));
                    y2D0.a.N().A(c1415t1B, y2D0.a.z().n(str2));
                    bundle = c1415t1B.d;
                    bundle.putLong("_c", 1L);
                    y2D0.a.b().q().a("Marking in-app purchase as real-time");
                    bundle.putLong("_r", 1L);
                    bundle.putString("_o", c1423v.c);
                    if (y2D0.a.N().T(e1L1.s0())) {
                        y2D0.a.N().C(bundle, "_dbg", 1L);
                        y2D0.a.N().C(bundle, "_r", 1L);
                    }
                    rVarV = y2D0.b.W().V(str2, c1423v.a);
                    if (rVarV == null) {
                        c1406r2 = c1406r2R;
                        bundle2 = bundle;
                        e1 = e1L1;
                        rVarC = new r(str2, c1423v.a, 0L, 0L, 0L, c1423v.d, 0L, null, null, null, null);
                        str = null;
                        j = 0;
                    } else {
                        bundle2 = bundle;
                        c1406r2 = c1406r2R;
                        e1 = e1L1;
                        str = null;
                        long j2 = rVarV.f;
                        rVarC = rVarV.c(c1423v.d);
                        j = j2;
                    }
                    r rVar = rVarC;
                    y2D0.b.W().q(rVar);
                    c1399q = new C1399q(y2D0.a, c1423v.c, str2, c1423v.a, c1423v.d, j, bundle2);
                    c1002t1A = C1009u1.A();
                    c1002t1A.J(c1399q.d);
                    c1002t1A.D(c1399q.b);
                    c1002t1A.I(c1399q.e);
                    c1408s = new C1408s(c1399q.f);
                    while (c1408s.hasNext()) {
                        String next = c1408s.next();
                        c1030x1A = C1037y1.A();
                        c1030x1A.F(next);
                        objB0 = c1399q.f.b0(next);
                        if (objB0 != null) {
                            y2D0.b.g0().J(c1030x1A, objB0);
                            c1002t1A.z(c1030x1A);
                        }
                    }
                    e1.G0(c1002t1A);
                    com.google.android.gms.internal.measurement.G1 g1W = com.google.android.gms.internal.measurement.I1.w();
                    C1016v1 c1016v1W = C1023w1.w();
                    c1016v1W.v(rVar.c);
                    c1016v1W.w(c1423v.a);
                    g1W.v(c1016v1W);
                    e1.d0(g1W);
                    e1.B0(y2D0.b.T().m(c1406r2.d0(), Collections.EMPTY_LIST, e1.w0(), Long.valueOf(c1002t1A.x()), Long.valueOf(c1002t1A.x())));
                    if (c1002t1A.N()) {
                        e1.l0(c1002t1A.x());
                        e1.N(c1002t1A.x());
                    }
                    jX = c1406r2.X();
                    if (jX != 0) {
                        e1.e0(jX);
                    }
                    jZ = c1406r2.Z();
                    if (jZ != 0) {
                        e1.f0(jZ);
                    } else if (jX != 0) {
                        e1.f0(jX);
                    }
                    strB = c1406r2.b();
                    n6.b();
                    if (y2D0.a.z().B(str, C1366j1.A0) && strB != null) {
                        e1.k0(strB);
                    }
                    c1406r2.e();
                    e1.D((int) c1406r2.Y());
                    y2D0.a.z().q();
                    e1.o0(68000L);
                    e1.n0(y2D0.a.c().a());
                    e1.j0(true);
                    if (y2D0.a.z().B(str, C1366j1.I0)) {
                        y2D0.b.h(e1.s0(), e1);
                    }
                    b1W.v(e1);
                    C1406r2 c1406r3 = c1406r2;
                    c1406r3.C(e1.z0());
                    c1406r3.z(e1.y0());
                    y2D0.b.W().p(c1406r3);
                    y2D0.b.W().o();
                    y2D0.b.W().f0();
                    try {
                        return y2D0.b.g0().O(((com.google.android.gms.internal.measurement.D1) b1W.s()).i());
                    } catch (IOException e) {
                        y2D0.a.b().r().c("Data loss. Failed to bundle and serialize. appId", C1410s1.z(str2), e);
                        return str;
                    }
                } catch (SecurityException e2) {
                    y2D0.a.b().q().b("app instance id encryption failed", e2.getMessage());
                    bArr = new byte[0];
                    m4Var = y2D0.b;
                }
            } else {
                Pair pairN = y2D0.b.e0().n(c1406r2R.d0(), c0755bV);
                if (!c1406r2R.I() || TextUtils.isEmpty((CharSequence) pairN.first)) {
                    y2D0.a.A().k();
                    e1L1.K(Build.MODEL);
                    y2D0.a.A().k();
                    e1L1.a0(Build.VERSION.RELEASE);
                    e1L1.m0((int) y2D0.a.A().p());
                    e1L1.q0(y2D0.a.A().q());
                    if (c0755bV.i(EnumC0754a.ANALYTICS_STORAGE)) {
                        e1L1.z(Y2.e((String) C0819m.l(c1406r2R.e0()), Long.toString(c1423v.d)));
                    }
                    if (!TextUtils.isEmpty(c1406r2R.h0())) {
                        e1L1.V((String) C0819m.l(c1406r2R.h0()));
                    }
                    strD0 = c1406r2R.d0();
                    listC0 = y2D0.b.W().c0(strD0);
                    it = listC0.iterator();
                    do {
                        if (!it.hasNext()) {
                            r4Var = null;
                            break;
                        }
                        r4Var = (r4) it.next();
                    } while (!"_lte".equals(r4Var.c));
                    if (r4Var != null) {
                        list = listC0;
                        r4 r4Var3 = new r4(strD0, "auto", "_lte", y2D0.a.c().a(), 0L);
                        list.add(r4Var3);
                        y2D0.b.W().x(r4Var3);
                    } else {
                        list = listC0;
                        r4 r4Var4 = new r4(strD0, "auto", "_lte", y2D0.a.c().a(), 0L);
                        list.add(r4Var4);
                        y2D0.b.W().x(r4Var4);
                    }
                    o4VarG0 = y2D0.b.g0();
                    o4VarG0.a.b().v().a("Checking account type status for ad personalization signals");
                    if (o4VarG0.a.A().s()) {
                        strD1 = c1406r2R.d0();
                        C0819m.l(strD1);
                        if (c1406r2R.I()) {
                            o4VarG0.a.b().q().a("Turning off ad personalization due to account type");
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if ("_npa".equals(((r4) it2.next()).c)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            list.add(new r4(strD1, "auto", "_npa", o4VarG0.a.c().a(), 1L));
                        }
                    }
                    o1Arr = new com.google.android.gms.internal.measurement.O1[list.size()];
                    while (i < list.size()) {
                        com.google.android.gms.internal.measurement.N1 n1Z2 = com.google.android.gms.internal.measurement.O1.z();
                        n1Z2.A(((r4) list.get(i)).c);
                        n1Z2.B(((r4) list.get(i)).d);
                        y2D0.b.g0().K(n1Z2, ((r4) list.get(i)).e);
                        o1Arr[i] = (com.google.android.gms.internal.measurement.O1) n1Z2.s();
                    }
                    e1L1.F0(Arrays.asList(o1Arr));
                    C1415t1 c1415t1B2 = C1415t1.b(c1423v);
                    y2D0.a.N().z(c1415t1B2.d, y2D0.b.W().Q(str2));
                    y2D0.a.N().A(c1415t1B2, y2D0.a.z().n(str2));
                    bundle = c1415t1B2.d;
                    bundle.putLong("_c", 1L);
                    y2D0.a.b().q().a("Marking in-app purchase as real-time");
                    bundle.putLong("_r", 1L);
                    bundle.putString("_o", c1423v.c);
                    if (y2D0.a.N().T(e1L1.s0())) {
                        y2D0.a.N().C(bundle, "_dbg", 1L);
                        y2D0.a.N().C(bundle, "_r", 1L);
                    }
                    rVarV = y2D0.b.W().V(str2, c1423v.a);
                    if (rVarV == null) {
                        c1406r2 = c1406r2R;
                        bundle2 = bundle;
                        e1 = e1L1;
                        rVarC = new r(str2, c1423v.a, 0L, 0L, 0L, c1423v.d, 0L, null, null, null, null);
                        str = null;
                        j = 0;
                    } else {
                        bundle2 = bundle;
                        c1406r2 = c1406r2R;
                        e1 = e1L1;
                        str = null;
                        long j3 = rVarV.f;
                        rVarC = rVarV.c(c1423v.d);
                        j = j3;
                    }
                    r rVar2 = rVarC;
                    y2D0.b.W().q(rVar2);
                    c1399q = new C1399q(y2D0.a, c1423v.c, str2, c1423v.a, c1423v.d, j, bundle2);
                    c1002t1A = C1009u1.A();
                    c1002t1A.J(c1399q.d);
                    c1002t1A.D(c1399q.b);
                    c1002t1A.I(c1399q.e);
                    c1408s = new C1408s(c1399q.f);
                    while (c1408s.hasNext()) {
                        String next2 = c1408s.next();
                        c1030x1A = C1037y1.A();
                        c1030x1A.F(next2);
                        objB0 = c1399q.f.b0(next2);
                        if (objB0 != null) {
                            y2D0.b.g0().J(c1030x1A, objB0);
                            c1002t1A.z(c1030x1A);
                        }
                    }
                    e1.G0(c1002t1A);
                    com.google.android.gms.internal.measurement.G1 g1W2 = com.google.android.gms.internal.measurement.I1.w();
                    C1016v1 c1016v1W2 = C1023w1.w();
                    c1016v1W2.v(rVar2.c);
                    c1016v1W2.w(c1423v.a);
                    g1W2.v(c1016v1W2);
                    e1.d0(g1W2);
                    e1.B0(y2D0.b.T().m(c1406r2.d0(), Collections.EMPTY_LIST, e1.w0(), Long.valueOf(c1002t1A.x()), Long.valueOf(c1002t1A.x())));
                    if (c1002t1A.N()) {
                        e1.l0(c1002t1A.x());
                        e1.N(c1002t1A.x());
                    }
                    jX = c1406r2.X();
                    if (jX != 0) {
                        e1.e0(jX);
                    }
                    jZ = c1406r2.Z();
                    if (jZ != 0) {
                        e1.f0(jZ);
                    } else if (jX != 0) {
                        e1.f0(jX);
                    }
                    strB = c1406r2.b();
                    n6.b();
                    if (y2D0.a.z().B(str, C1366j1.A0)) {
                        e1.k0(strB);
                    }
                    c1406r2.e();
                    e1.D((int) c1406r2.Y());
                    y2D0.a.z().q();
                    e1.o0(68000L);
                    e1.n0(y2D0.a.c().a());
                    e1.j0(true);
                    if (y2D0.a.z().B(str, C1366j1.I0)) {
                        y2D0.b.h(e1.s0(), e1);
                    }
                    b1W.v(e1);
                    C1406r2 c1406r4 = c1406r2;
                    c1406r4.C(e1.z0());
                    c1406r4.z(e1.y0());
                    y2D0.b.W().p(c1406r4);
                    y2D0.b.W().o();
                    y2D0.b.W().f0();
                    return y2D0.b.g0().O(((com.google.android.gms.internal.measurement.D1) b1W.s()).i());
                }
                try {
                    e1L1.h0(Y2.e((String) pairN.first, Long.toString(c1423v.d)));
                    Object obj = pairN.second;
                    if (obj != null) {
                        e1L1.Z(((Boolean) obj).booleanValue());
                    }
                    y2D0.a.A().k();
                    e1L1.K(Build.MODEL);
                    y2D0.a.A().k();
                    e1L1.a0(Build.VERSION.RELEASE);
                    e1L1.m0((int) y2D0.a.A().p());
                    e1L1.q0(y2D0.a.A().q());
                    if (c0755bV.i(EnumC0754a.ANALYTICS_STORAGE)) {
                        e1L1.z(Y2.e((String) C0819m.l(c1406r2R.e0()), Long.toString(c1423v.d)));
                    }
                    if (!TextUtils.isEmpty(c1406r2R.h0())) {
                        e1L1.V((String) C0819m.l(c1406r2R.h0()));
                    }
                    strD0 = c1406r2R.d0();
                    listC0 = y2D0.b.W().c0(strD0);
                    it = listC0.iterator();
                    do {
                        if (!it.hasNext()) {
                            r4Var = null;
                            break;
                        }
                        r4Var = (r4) it.next();
                    } while (!"_lte".equals(r4Var.c));
                    if (r4Var != null) {
                        list = listC0;
                        r4 r4Var5 = new r4(strD0, "auto", "_lte", y2D0.a.c().a(), 0L);
                        list.add(r4Var5);
                        y2D0.b.W().x(r4Var5);
                    } else {
                        list = listC0;
                        r4 r4Var6 = new r4(strD0, "auto", "_lte", y2D0.a.c().a(), 0L);
                        list.add(r4Var6);
                        y2D0.b.W().x(r4Var6);
                    }
                    o4VarG0 = y2D0.b.g0();
                    o4VarG0.a.b().v().a("Checking account type status for ad personalization signals");
                    if (o4VarG0.a.A().s()) {
                        strD1 = c1406r2R.d0();
                        C0819m.l(strD1);
                        if (c1406r2R.I()) {
                            o4VarG0.a.b().q().a("Turning off ad personalization due to account type");
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if ("_npa".equals(((r4) it2.next()).c)) {
                                    it2.remove();
                                    break;
                                }
                            }
                            list.add(new r4(strD1, "auto", "_npa", o4VarG0.a.c().a(), 1L));
                        }
                    }
                    o1Arr = new com.google.android.gms.internal.measurement.O1[list.size()];
                    while (i < list.size()) {
                        com.google.android.gms.internal.measurement.N1 n1Z3 = com.google.android.gms.internal.measurement.O1.z();
                        n1Z3.A(((r4) list.get(i)).c);
                        n1Z3.B(((r4) list.get(i)).d);
                        y2D0.b.g0().K(n1Z3, ((r4) list.get(i)).e);
                        o1Arr[i] = (com.google.android.gms.internal.measurement.O1) n1Z3.s();
                    }
                    e1L1.F0(Arrays.asList(o1Arr));
                    C1415t1 c1415t1B3 = C1415t1.b(c1423v);
                    y2D0.a.N().z(c1415t1B3.d, y2D0.b.W().Q(str2));
                    y2D0.a.N().A(c1415t1B3, y2D0.a.z().n(str2));
                    bundle = c1415t1B3.d;
                    bundle.putLong("_c", 1L);
                    y2D0.a.b().q().a("Marking in-app purchase as real-time");
                    bundle.putLong("_r", 1L);
                    bundle.putString("_o", c1423v.c);
                    if (y2D0.a.N().T(e1L1.s0())) {
                        y2D0.a.N().C(bundle, "_dbg", 1L);
                        y2D0.a.N().C(bundle, "_r", 1L);
                    }
                    rVarV = y2D0.b.W().V(str2, c1423v.a);
                    if (rVarV == null) {
                        c1406r2 = c1406r2R;
                        bundle2 = bundle;
                        e1 = e1L1;
                        rVarC = new r(str2, c1423v.a, 0L, 0L, 0L, c1423v.d, 0L, null, null, null, null);
                        str = null;
                        j = 0;
                    } else {
                        bundle2 = bundle;
                        c1406r2 = c1406r2R;
                        e1 = e1L1;
                        str = null;
                        long j4 = rVarV.f;
                        rVarC = rVarV.c(c1423v.d);
                        j = j4;
                    }
                    r rVar3 = rVarC;
                    y2D0.b.W().q(rVar3);
                    c1399q = new C1399q(y2D0.a, c1423v.c, str2, c1423v.a, c1423v.d, j, bundle2);
                    c1002t1A = C1009u1.A();
                    c1002t1A.J(c1399q.d);
                    c1002t1A.D(c1399q.b);
                    c1002t1A.I(c1399q.e);
                    c1408s = new C1408s(c1399q.f);
                    while (c1408s.hasNext()) {
                        String next3 = c1408s.next();
                        c1030x1A = C1037y1.A();
                        c1030x1A.F(next3);
                        objB0 = c1399q.f.b0(next3);
                        if (objB0 != null) {
                            y2D0.b.g0().J(c1030x1A, objB0);
                            c1002t1A.z(c1030x1A);
                        }
                    }
                    e1.G0(c1002t1A);
                    com.google.android.gms.internal.measurement.G1 g1W3 = com.google.android.gms.internal.measurement.I1.w();
                    C1016v1 c1016v1W3 = C1023w1.w();
                    c1016v1W3.v(rVar3.c);
                    c1016v1W3.w(c1423v.a);
                    g1W3.v(c1016v1W3);
                    e1.d0(g1W3);
                    e1.B0(y2D0.b.T().m(c1406r2.d0(), Collections.EMPTY_LIST, e1.w0(), Long.valueOf(c1002t1A.x()), Long.valueOf(c1002t1A.x())));
                    if (c1002t1A.N()) {
                        e1.l0(c1002t1A.x());
                        e1.N(c1002t1A.x());
                    }
                    jX = c1406r2.X();
                    if (jX != 0) {
                        e1.e0(jX);
                    }
                    jZ = c1406r2.Z();
                    if (jZ != 0) {
                        e1.f0(jZ);
                    } else if (jX != 0) {
                        e1.f0(jX);
                    }
                    strB = c1406r2.b();
                    n6.b();
                    if (y2D0.a.z().B(str, C1366j1.A0)) {
                        e1.k0(strB);
                    }
                    c1406r2.e();
                    e1.D((int) c1406r2.Y());
                    y2D0.a.z().q();
                    e1.o0(68000L);
                    e1.n0(y2D0.a.c().a());
                    e1.j0(true);
                    if (y2D0.a.z().B(str, C1366j1.I0)) {
                        y2D0.b.h(e1.s0(), e1);
                    }
                    b1W.v(e1);
                    C1406r2 c1406r5 = c1406r2;
                    c1406r5.C(e1.z0());
                    c1406r5.z(e1.y0());
                    y2D0.b.W().p(c1406r5);
                    y2D0.b.W().o();
                    y2D0.b.W().f0();
                    return y2D0.b.g0().O(((com.google.android.gms.internal.measurement.D1) b1W.s()).i());
                } catch (SecurityException e3) {
                    y2D0.a.b().q().b("Resettable device id encryption failed", e3.getMessage());
                    bArr = new byte[0];
                    m4Var = y2D0.b;
                }
            }
            m4Var.W().f0();
            return bArr;
        } catch (Throwable th) {
            y2D0.b.W().f0();
            throw th;
        }
    }
}
