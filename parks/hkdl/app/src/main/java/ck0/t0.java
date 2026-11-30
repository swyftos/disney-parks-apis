package ck0;

import android.net.Uri;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.twobigears.audio360.AudioEngine;
import g1.c7;
import g1.g7;
import g1.k7;
import g1.u7;
import i2.C0108v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.l3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import p003zj0.Attachment;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u001aÍ\u0001\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00062\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00102\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00072\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0007\u0012\u0004\u0012\u00020\t0\u0010H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a(\u0010\u001c\u001a\u00020\t2\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\"\u0010#\u001a½\u0001\u0010%\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00072\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00062\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00102\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0007\u0012\u0004\u0012\u00020\t0\u0010H\u0003¢\u0006\u0004\b%\u0010&\u001a%\u0010'\u001a\u00020\t2\u0006\u0010$\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b'\u0010#\u001a%\u0010(\u001a\u00020\t2\u0006\u0010$\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b(\u0010#\u001a\u001b\u0010)\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0001¢\u0006\u0004\b)\u0010*¨\u0006.²\u0006\u000e\u0010+\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "chatState", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Lkotlin/Function2;", "", "", "Landroid/net/Uri;", "", "onSend", "Lkotlin/Function0;", "onMidSessionStart", "", "defaultBottomSheetVisibility", "sendTypingEvent", "Lkotlin/Function1;", "showSnackBar", "inputText", "onTextChanged", "Lzj0/i;", "inputAttachments", "onAttachmentsChanged", "V", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "content", "i0", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "g0", "(Landroidx/compose/runtime/Composer;I)V", "isMidSessionPreChatSubmitted", "onClick", "l0", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "isEnabled", "C", "(ZZLcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "S", "p0", "b0", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Landroidx/compose/runtime/Composer;I)V", "isMidSessionPreChatSubmittedLock", "isActionMenuVisible", "text", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedInputBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedInputBar.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ChatFeedInputBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1282#2,6:398\n1282#2,6:404\n1282#2,6:410\n1282#2,6:416\n1282#2,6:460\n1282#2,6:507\n1282#2,6:513\n1282#2,6:519\n1282#2,6:525\n1282#2,6:531\n1282#2,6:537\n1282#2,6:576\n1282#2,6:582\n1282#2,6:588\n1282#2,6:594\n1282#2,6:600\n1282#2,6:619\n1282#2,6:638\n1282#2,6:644\n99#3,6:422\n106#3:458\n99#3:466\n96#3,9:467\n106#3:506\n99#3,6:543\n106#3:609\n80#4,6:428\n87#4,3:443\n90#4,2:452\n94#4:457\n80#4,6:476\n87#4,3:491\n90#4,2:500\n94#4:505\n80#4,6:549\n87#4,3:564\n90#4,2:573\n94#4:608\n391#5,9:434\n400#5,3:454\n391#5,9:482\n400#5,3:502\n391#5,9:555\n400#5:575\n401#5,2:606\n4360#6,6:446\n4360#6,6:494\n4360#6,6:567\n75#7:459\n85#8:610\n117#8,2:611\n85#8:613\n117#8,2:614\n85#8:616\n117#8,2:617\n1617#9,9:625\n1869#9:634\n1870#9:636\n1626#9:637\n1#10:635\n*S KotlinDebug\n*F\n+ 1 ChatFeedInputBar.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ChatFeedInputBarKt\n*L\n56#1:398,6\n58#1:404,6\n60#1:410,6\n91#1:416,6\n126#1:460,6\n159#1:507,6\n161#1:513,6\n162#1:519,6\n164#1:525,6\n167#1:531,6\n168#1:537,6\n179#1:576,6\n197#1:582,6\n202#1:588,6\n220#1:594,6\n221#1:600,6\n207#1:619,6\n290#1:638,6\n291#1:644,6\n87#1:422,6\n87#1:458\n129#1:466\n129#1:467,9\n129#1:506\n170#1:543,6\n170#1:609\n87#1:428,6\n87#1:443,3\n87#1:452,2\n87#1:457\n129#1:476,6\n129#1:491,3\n129#1:500,2\n129#1:505\n170#1:549,6\n170#1:564,3\n170#1:573,2\n170#1:608\n87#1:434,9\n87#1:454,3\n129#1:482,9\n129#1:502,3\n170#1:555,9\n170#1:575\n170#1:606,2\n87#1:446,6\n129#1:494,6\n170#1:567,6\n103#1:459\n126#1:610\n126#1:611,2\n164#1:613\n164#1:614,2\n167#1:616\n167#1:617,2\n208#1:625,9\n208#1:634\n208#1:636\n208#1:637\n208#1:635\n*E\n"})
public final class t0 {
    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0160  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0177  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:123:0x018b  */
    /* JADX WARN: Code duplicated, block: B:126:0x019c  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:143:0x0257  */
    /* JADX WARN: Code duplicated, block: B:146:0x0263  */
    /* JADX WARN: Code duplicated, block: B:147:0x0267  */
    /* JADX WARN: Code duplicated, block: B:152:0x0296  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:171:0x0301  */
    /* JADX WARN: Code duplicated, block: B:173:0x0308  */
    /* JADX WARN: Code duplicated, block: B:176:0x032d  */
    /* JADX WARN: Code duplicated, block: B:177:0x032f  */
    /* JADX WARN: Code duplicated, block: B:180:0x033c  */
    /* JADX WARN: Code duplicated, block: B:181:0x033e  */
    /* JADX WARN: Code duplicated, block: B:186:0x034c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0364  */
    /* JADX WARN: Code duplicated, block: B:190:0x0366  */
    /* JADX WARN: Code duplicated, block: B:195:0x0374  */
    /* JADX WARN: Code duplicated, block: B:198:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:202:0x03da  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:210:0x0419  */
    /* JADX WARN: Code duplicated, block: B:213:0x0424  */
    /* JADX WARN: Code duplicated, block: B:216:0x0437  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    private static final void C(boolean z, final boolean z2, final AttachmentConfiguration attachmentConfiguration, final Function2<? super String, ? super List<? extends Uri>, Unit> function2, final Function0<Unit> function0, final List<Attachment> list, Function1<? super String, Unit> function1, String str, Function1<? super String, Unit> function3, Function1<? super List<Attachment>, Unit> function4, Composer composer, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        AttachmentConfiguration attachmentConfiguration2;
        Function1<? super String, Unit> function5;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        Composer composer2;
        final String str2;
        final Function1<? super String, Unit> function6;
        final Function1<? super List<Attachment>, Unit> function7;
        final Function1<? super String, Unit> function8;
        final boolean z6;
        d3 d3VarF;
        Function1<? super String, Unit> function9;
        String str3;
        final Function1<? super String, Unit> function10;
        final Function1<? super List<Attachment>, Unit> function11;
        Object objO;
        Composer.a aVar;
        final k1.o1 o1Var;
        boolean endUserToAgent;
        int i10;
        boolean z7;
        Object objO2;
        final k1.o1 o1Var2;
        boolean zChanged;
        Object objO3;
        final SnapshotStateList snapshotStateList;
        pk0.a.c cVar;
        pk0.a aVar2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        boolean z8;
        float f;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO4;
        int i11;
        boolean z12;
        boolean z13;
        Object objO5;
        final Function1<? super List<Attachment>, Unit> function12;
        boolean z14;
        Object objO6;
        boolean z15;
        Object objO7;
        Object objO8;
        Object objO9;
        Object objO10;
        Object objO11;
        Composer composerD = composer.D(-1750671924);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
            z3 = z;
        } else if ((i & 6) == 0) {
            z3 = z;
            i3 = (composerD.w(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            z4 = z2;
            i3 |= composerD.w(z4) ? 32 : 16;
        } else {
            z4 = z2;
        }
        if ((i & 384) == 0) {
            attachmentConfiguration2 = attachmentConfiguration;
            i3 |= composerD.R(attachmentConfiguration2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            attachmentConfiguration2 = attachmentConfiguration;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerD.R(list) ? 131072 : 65536;
        }
        int i13 = i2 & 64;
        if (i13 == 0) {
            if ((i & 1572864) == 0) {
                function5 = function1;
                i3 |= composerD.R(function5) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.changed(str)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            i6 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i6 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i3 |= i7;
            }
            i8 = i2 & 512;
            if (i8 != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerD.R(function4)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                if (i12 != 0) {
                    z3 = true;
                }
                if (i13 != 0) {
                    objO11 = composerD.O();
                    if (objO11 == Composer.a.a()) {
                        objO11 = new Function1() { // from class: ck0.t
                            public final Object invoke(Object obj) {
                                return t0.D((String) obj);
                            }
                        };
                        composerD.I(objO11);
                    }
                    function9 = (Function1) objO11;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                if (i6 != 0) {
                    objO10 = composerD.O();
                    if (objO10 == Composer.a.a()) {
                        objO10 = new Function1() { // from class: ck0.u
                            public final Object invoke(Object obj) {
                                return t0.E((String) obj);
                            }
                        };
                        composerD.I(objO10);
                    }
                    function10 = (Function1) objO10;
                } else {
                    function10 = function3;
                }
                if (i8 != 0) {
                    objO9 = composerD.O();
                    if (objO9 == Composer.a.a()) {
                        objO9 = new Function1() { // from class: ck0.v
                            public final Object invoke(Object obj) {
                                return t0.N((List) obj);
                            }
                        };
                        composerD.I(objO9);
                    }
                    function11 = (Function1) objO9;
                } else {
                    function11 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1750671924, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ActiveChatInputBar (ChatFeedInputBar.kt:162)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i(Boolean.valueOf(z4), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (k1.o1) objO;
                endUserToAgent = attachmentConfiguration2.getEndUserToAgent();
                i10 = i3;
                if ((i3 & 29360128) == 8388608) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO2 = composerD.O();
                if (z7 || objO2 == aVar.a()) {
                    k1.o1 o1VarI = androidx.compose.runtime.d0.i(str3, (l3) null, 2, (Object) null);
                    composerD.I(o1VarI);
                    objO2 = o1VarI;
                }
                o1Var2 = (k1.o1) objO2;
                zChanged = composerD.changed(list);
                String str4 = str3;
                objO3 = composerD.O();
                if (zChanged || objO3 == aVar.a()) {
                    objO3 = androidx.compose.runtime.d0.r(list);
                    composerD.I(objO3);
                }
                snapshotStateList = (SnapshotStateList) objO3;
                Modifier.a aVar3 = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(aVar3, pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputBarBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                cVar = pk0.a.c.a;
                Modifier modifierP = androidx.compose.foundation.layout.o2.p(modifierD, 0.0f, cVar.f(), 1, (Object) null);
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                aVar2 = pk0.a.a;
                float fA = aVar2.a();
                y1.e.a aVar4 = y1.e.a;
                u2.d0 d0VarB = b3.b(iVar.s(fA, aVar4.g()), aVar4.a(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierP);
                w2.g.a aVar5 = w2.g.y0;
                function0A = aVar5.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar5.e());
                q3.b(composerA, c0VarI, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar5.f());
                f3 f3Var = f3.a;
                if (endUserToAgent) {
                    composerD.v(715646208);
                    objO8 = composerD.O();
                    if (objO8 == aVar.a()) {
                        objO8 = new Function0() { // from class: ck0.w
                            public final Object invoke() {
                                return t0.F(o1Var);
                            }
                        };
                        composerD.I(objO8);
                    }
                    S(z3, (Function0) objO8, composerD, (i10 & 14) | 48);
                } else {
                    composerD.v(708094298);
                }
                composerD.t();
                if (z3 || (Q(o1Var2).length() <= 0 && snapshotStateList.isEmpty())) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                Modifier modifierC = e3.c(f3Var, aVar3, 1.0f, false, 2, (Object) null);
                if (endUserToAgent) {
                    f = aVar2.a();
                } else {
                    f = cVar.f();
                }
                Modifier modifierR = androidx.compose.foundation.layout.o2.r(modifierC, f, 0.0f, cVar.f(), 0.0f, 10, (Object) null);
                String strQ = Q(o1Var2);
                boolean zChanged2 = composerD.changed(o1Var2);
                if ((i10 & 234881024) == 67108864) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z16 = zChanged2 | z9;
                if ((i10 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z16 | z10;
                objO4 = composerD.O();
                if (z11 || objO4 == aVar.a()) {
                    objO4 = new Function1() { // from class: ck0.x
                        public final Object invoke(Object obj) {
                            return t0.G(function10, function0, o1Var2, (String) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function13 = (Function1) objO4;
                boolean zChanged3 = composerD.changed(snapshotStateList);
                i11 = i10 & 1879048192;
                if (i11 == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | zChanged3;
                objO5 = composerD.O();
                if (z13 || objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: ck0.y
                        public final Object invoke(Object obj) {
                            return t0.H(snapshotStateList, function11, ((Integer) obj).intValue());
                        }
                    };
                    composerD.I(objO5);
                }
                function12 = function11;
                final Function1<? super String, Unit> function14 = function10;
                final boolean z17 = z8;
                z14 = true;
                y2.f(modifierR, z3, strQ, snapshotStateList, function13, (Function1) objO5, s1.v.e(1151051881, true, new Function2() { // from class: ck0.z
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.I(z17, function2, o1Var2, snapshotStateList, function14, function12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i10 << 3) & 112) | 1572864, 0);
                boolean zO = O(o1Var);
                int size = snapshotStateList.size();
                objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    objO6 = new Function0() { // from class: ck0.a0
                        public final Object invoke() {
                            return t0.K(o1Var);
                        }
                    };
                    composerD.I(objO6);
                }
                Function0 function15 = (Function0) objO6;
                boolean zChanged4 = composerD.changed(snapshotStateList);
                if (i11 != 536870912) {
                    z14 = false;
                }
                z15 = zChanged4 | z14;
                objO7 = composerD.O();
                if (z15 || objO7 == aVar.a()) {
                    objO7 = new Function1() { // from class: ck0.b0
                        public final Object invoke(Object obj) {
                            return t0.L(snapshotStateList, function12, (List) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                Function1<? super String, Unit> function16 = function9;
                composer2 = composerD;
                q.u(zO, size, function15, (Function1) objO7, function16, attachmentConfiguration, null, composer2, ((i10 >> 6) & 57344) | 384 | ((i10 << 9) & 458752), 64);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function10;
                function8 = function16;
                str2 = str4;
                function7 = function12;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            z6 = z3;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.M(z6, z2, attachmentConfiguration, function2, function0, list, function8, str2, function6, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function5 = function1;
        i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.changed(str)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i3 |= i5;
        }
        i6 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
        if (i6 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerD.R(function3)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i3 |= i7;
        }
        i8 = i2 & 512;
        if (i8 != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerD.R(function4)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        if ((i3 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerD.g(z5, i3 & 1)) {
            if (i12 != 0) {
                z3 = true;
            }
            if (i13 != 0) {
                objO11 = composerD.O();
                if (objO11 == Composer.a.a()) {
                    objO11 = new Function1() { // from class: ck0.t
                        public final Object invoke(Object obj) {
                            return t0.D((String) obj);
                        }
                    };
                    composerD.I(objO11);
                }
                function9 = (Function1) objO11;
            } else {
                function9 = function5;
            }
            if (i4 != 0) {
                str3 = "";
            } else {
                str3 = str;
            }
            if (i6 != 0) {
                objO10 = composerD.O();
                if (objO10 == Composer.a.a()) {
                    objO10 = new Function1() { // from class: ck0.u
                        public final Object invoke(Object obj) {
                            return t0.E((String) obj);
                        }
                    };
                    composerD.I(objO10);
                }
                function10 = (Function1) objO10;
            } else {
                function10 = function3;
            }
            if (i8 != 0) {
                objO9 = composerD.O();
                if (objO9 == Composer.a.a()) {
                    objO9 = new Function1() { // from class: ck0.v
                        public final Object invoke(Object obj) {
                            return t0.N((List) obj);
                        }
                    };
                    composerD.I(objO9);
                }
                function11 = (Function1) objO9;
            } else {
                function11 = function4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1750671924, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ActiveChatInputBar (ChatFeedInputBar.kt:162)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.valueOf(z4), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (k1.o1) objO;
            endUserToAgent = attachmentConfiguration2.getEndUserToAgent();
            i10 = i3;
            if ((i3 & 29360128) == 8388608) {
                z7 = true;
            } else {
                z7 = false;
            }
            objO2 = composerD.O();
            if (z7) {
                k1.o1 o1VarI2 = androidx.compose.runtime.d0.i(str3, (l3) null, 2, (Object) null);
                composerD.I(o1VarI2);
                objO2 = o1VarI2;
            } else {
                k1.o1 o1VarI3 = androidx.compose.runtime.d0.i(str3, (l3) null, 2, (Object) null);
                composerD.I(o1VarI3);
                objO2 = o1VarI3;
            }
            o1Var2 = (k1.o1) objO2;
            zChanged = composerD.changed(list);
            String str5 = str3;
            objO3 = composerD.O();
            if (zChanged) {
                objO3 = androidx.compose.runtime.d0.r(list);
                composerD.I(objO3);
            } else {
                objO3 = androidx.compose.runtime.d0.r(list);
                composerD.I(objO3);
            }
            snapshotStateList = (SnapshotStateList) objO3;
            Modifier.a aVar6 = Modifier.a;
            Modifier modifierD2 = androidx.compose.foundation.h.d(aVar6, pk0.k.j(u7.a, composerD, u7.b).getCommon().getInputBarBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            cVar = pk0.a.c.a;
            Modifier modifierP2 = androidx.compose.foundation.layout.o2.p(modifierD2, 0.0f, cVar.f(), 1, (Object) null);
            androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
            aVar2 = pk0.a.a;
            float fA2 = aVar2.a();
            y1.e.a aVar7 = y1.e.a;
            u2.d0 d0VarB2 = b3.b(iVar2.s(fA2, aVar7.g()), aVar7.a(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP2);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar8.e());
            q3.b(composerA, c0VarI2, aVar8.g());
            function2B = aVar8.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar8.f());
            f3 f3Var2 = f3.a;
            if (endUserToAgent) {
                composerD.v(715646208);
                objO8 = composerD.O();
                if (objO8 == aVar.a()) {
                    objO8 = new Function0() { // from class: ck0.w
                        public final Object invoke() {
                            return t0.F(o1Var);
                        }
                    };
                    composerD.I(objO8);
                }
                S(z3, (Function0) objO8, composerD, (i10 & 14) | 48);
            } else {
                composerD.v(708094298);
            }
            composerD.t();
            if (z3) {
                z8 = false;
            } else {
                z8 = false;
            }
            Modifier modifierC2 = e3.c(f3Var2, aVar6, 1.0f, false, 2, (Object) null);
            if (endUserToAgent) {
                f = aVar2.a();
            } else {
                f = cVar.f();
            }
            Modifier modifierR2 = androidx.compose.foundation.layout.o2.r(modifierC2, f, 0.0f, cVar.f(), 0.0f, 10, (Object) null);
            String strQ2 = Q(o1Var2);
            boolean zChanged5 = composerD.changed(o1Var2);
            if ((i10 & 234881024) == 67108864) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z18 = zChanged5 | z9;
            if ((i10 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z18 | z10;
            objO4 = composerD.O();
            if (z11) {
                objO4 = new Function1() { // from class: ck0.x
                    public final Object invoke(Object obj) {
                        return t0.G(function10, function0, o1Var2, (String) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: ck0.x
                    public final Object invoke(Object obj) {
                        return t0.G(function10, function0, o1Var2, (String) obj);
                    }
                };
                composerD.I(objO4);
            }
            Function1 function17 = (Function1) objO4;
            boolean zChanged6 = composerD.changed(snapshotStateList);
            i11 = i10 & 1879048192;
            if (i11 == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | zChanged6;
            objO5 = composerD.O();
            if (z13) {
                objO5 = new Function1() { // from class: ck0.y
                    public final Object invoke(Object obj) {
                        return t0.H(snapshotStateList, function11, ((Integer) obj).intValue());
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: ck0.y
                    public final Object invoke(Object obj) {
                        return t0.H(snapshotStateList, function11, ((Integer) obj).intValue());
                    }
                };
                composerD.I(objO5);
            }
            function12 = function11;
            final Function1 function18 = function10;
            final boolean z19 = z8;
            z14 = true;
            y2.f(modifierR2, z3, strQ2, snapshotStateList, function17, (Function1) objO5, s1.v.e(1151051881, true, new Function2() { // from class: ck0.z
                public final Object invoke(Object obj, Object obj2) {
                    return t0.I(z19, function2, o1Var2, snapshotStateList, function18, function12, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i10 << 3) & 112) | 1572864, 0);
            boolean zO2 = O(o1Var);
            int size2 = snapshotStateList.size();
            objO6 = composerD.O();
            if (objO6 == aVar.a()) {
                objO6 = new Function0() { // from class: ck0.a0
                    public final Object invoke() {
                        return t0.K(o1Var);
                    }
                };
                composerD.I(objO6);
            }
            Function0 function19 = (Function0) objO6;
            boolean zChanged7 = composerD.changed(snapshotStateList);
            if (i11 != 536870912) {
                z14 = false;
            }
            z15 = zChanged7 | z14;
            objO7 = composerD.O();
            if (z15) {
                objO7 = new Function1() { // from class: ck0.b0
                    public final Object invoke(Object obj) {
                        return t0.L(snapshotStateList, function12, (List) obj);
                    }
                };
                composerD.I(objO7);
            } else {
                objO7 = new Function1() { // from class: ck0.b0
                    public final Object invoke(Object obj) {
                        return t0.L(snapshotStateList, function12, (List) obj);
                    }
                };
                composerD.I(objO7);
            }
            Function1<? super String, Unit> function110 = function9;
            composer2 = composerD;
            q.u(zO2, size2, function19, (Function1) objO7, function110, attachmentConfiguration, null, composer2, ((i10 >> 6) & 57344) | 384 | ((i10 << 9) & 458752), 64);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function10;
            function8 = function110;
            str2 = str5;
            function7 = function12;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = str;
            function6 = function3;
            function7 = function4;
            function8 = function5;
        }
        z6 = z3;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.d0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.M(z6, z2, attachmentConfiguration, function2, function0, list, function8, str2, function6, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(k1.o1 o1Var) {
        P(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Function1 function1, Function0 function0, k1.o1 o1Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        R(o1Var, str);
        function1.invoke(str);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(SnapshotStateList snapshotStateList, Function1 function1, int i) {
        snapshotStateList.remove(i);
        function1.invoke(CollectionsKt.filterNotNull(snapshotStateList));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(boolean z, final Function2 function2, final k1.o1 o1Var, final SnapshotStateList snapshotStateList, final Function1 function1, final Function1 function3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1151051881, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ActiveChatInputBar.<anonymous>.<anonymous> (ChatFeedInputBar.kt:206)");
            }
            boolean zChanged = composer.changed(function2) | composer.changed(o1Var) | composer.changed(snapshotStateList) | composer.changed(function1) | composer.changed(function3);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                Function0 function0 = new Function0() { // from class: ck0.g0
                    public final Object invoke() {
                        return t0.J(function2, snapshotStateList, function1, function3, o1Var);
                    }
                };
                composer.I(function0);
                objO = function0;
            }
            p0(z, (Function0) objO, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(Function2 function2, SnapshotStateList snapshotStateList, Function1 function1, Function1 function3, k1.o1 o1Var) {
        String strQ = Q(o1Var);
        ArrayList arrayList = new ArrayList();
        Iterator it = snapshotStateList.iterator();
        while (it.hasNext()) {
            Attachment attachment = (Attachment) it.next();
            Uri uri = attachment != null ? attachment.getUri() : null;
            if (uri != null) {
                arrayList.add(uri);
            }
        }
        function2.invoke(strQ, CollectionsKt.toList(arrayList));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        R(o1Var, i2.k.a(stringCompanionObject));
        function1.invoke(i2.k.a(stringCompanionObject));
        snapshotStateList.clear();
        function3.invoke(CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(k1.o1 o1Var) {
        P(o1Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(SnapshotStateList snapshotStateList, Function1 function1, List list) {
        Intrinsics.checkNotNullParameter(list, "newAttachments");
        snapshotStateList.addAll(list);
        function1.invoke(CollectionsKt.filterNotNull(snapshotStateList));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(boolean z, boolean z2, AttachmentConfiguration attachmentConfiguration, Function2 function2, Function0 function0, List list, Function1 function1, String str, Function1 function3, Function1 function4, int i, int i2, Composer composer, int i3) {
        C(z, z2, attachmentConfiguration, function2, function0, list, function1, str, function3, function4, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Unit.INSTANCE;
    }

    private static final boolean O(k1.o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void P(k1.o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    private static final String Q(k1.o1<String> o1Var) {
        return (String) o1Var.getValue();
    }

    private static final void R(k1.o1<String> o1Var, String str) {
        o1Var.setValue(str);
    }

    private static final void S(final boolean z, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final boolean z2;
        final Function0<Unit> function1;
        Composer composerD = composer.D(1684023273);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1684023273, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.AttachmentButton (ChatFeedInputBar.kt:234)");
            }
            z2 = z;
            function1 = function0;
            g7.c(function1, androidx.compose.foundation.layout.o2.p(Modifier.a, 0.0f, pk0.a.c.a.e(), 1, (Object) null), z2, (c7) null, (e0.m) null, (androidx.compose.ui.graphics.x1) null, s1.v.e(-1787351541, true, new Function2() { // from class: ck0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.T(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 1572912 | ((i2 << 6) & 896), 56);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            z2 = z;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.U(z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(boolean z, Composer composer, int i) {
        long iconDisabled;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1787351541, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.AttachmentButton.<anonymous> (ChatFeedInputBar.kt:240)");
            }
            if (z) {
                composer.v(342090361);
                iconDisabled = pk0.k.j(u7.a, composer, u7.b).getCommon().getIconBackground();
            } else {
                composer.v(342091959);
                iconDisabled = pk0.k.j(u7.a, composer, u7.b).getCommon().getIconDisabled();
            }
            composer.t();
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).a(composer, 0), b3.h.a(kj0.h.n, composer, 0), androidx.compose.foundation.layout.o2.n(androidx.compose.foundation.h.c(g3.r(Modifier.a, pk0.a.b.a.b()), iconDisabled, n0.h.g()), pk0.a.c.a.e()), C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getIconForeground(), pk0.k.k(u7Var, composer, i2).a(composer, 0)), composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(boolean z, Function0 function0, int i, Composer composer, int i2) {
        S(z, function0, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0166  */
    /* JADX WARN: Code duplicated, block: B:114:0x016a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:118:0x0182  */
    /* JADX WARN: Code duplicated, block: B:120:0x0185  */
    /* JADX WARN: Code duplicated, block: B:121:0x018d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0192  */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:153:0x0218  */
    /* JADX WARN: Code duplicated, block: B:155:0x0222  */
    /* JADX WARN: Code duplicated, block: B:158:0x0236  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x0113  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127  */
    /* JADX WARN: Code duplicated, block: B:96:0x012b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0135  */
    /* JADX WARN: Code duplicated, block: B:99:0x0138  */
    public static final void V(final com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar, final AttachmentConfiguration attachmentConfiguration, final Function2<? super String, ? super List<? extends Uri>, Unit> function2, final Function0<Unit> function0, boolean z, final Function0<Unit> function1, Function1<? super String, Unit> function3, String str, Function1<? super String, Unit> function4, List<Attachment> list, Function1<? super List<Attachment>, Unit> function5, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        boolean z2;
        int i5;
        Function1<? super String, Unit> function6;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        Composer composer2;
        final String str2;
        final Function1<? super String, Unit> function7;
        final List<Attachment> list2;
        final boolean z4;
        final Function1<? super String, Unit> function8;
        final Function1<? super List<Attachment>, Unit> function9;
        d3 d3VarF;
        final Function1<? super String, Unit> function10;
        boolean z5;
        final String str3;
        final Function1<? super String, Unit> function11;
        final List<Attachment> listEmptyList;
        final Function1<? super List<Attachment>, Unit> function12;
        boolean z6;
        final boolean z7;
        Object objO;
        Object objO2;
        Object objO3;
        int i16;
        Intrinsics.checkNotNullParameter(aVar, "chatState");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(function2, "onSend");
        Intrinsics.checkNotNullParameter(function0, "onMidSessionStart");
        Intrinsics.checkNotNullParameter(function1, "sendTypingEvent");
        Composer composerD = composer.D(-1351441893);
        if ((i & 6) == 0) {
            i4 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerD.R(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerD.R(function2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerD.R(function0) ? 2048 : 1024;
        }
        int i17 = i3 & 16;
        if (i17 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i4 |= composerD.w(z2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if (composerD.R(function1)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i4 |= i16;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i) == 0) {
                    function6 = function3;
                    if (composerD.R(function6)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerD.changed(str)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                i9 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                if (i9 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 512;
                if (i11 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerD.R(list)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 1024;
                    if (i13 != 0) {
                        i14 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerD.R(function5)) {
                            i15 = 4;
                        } else {
                            i15 = 2;
                        }
                        i14 = i2 | i15;
                    } else {
                        i14 = i2;
                    }
                    if ((i4 & 306783379) == 306783378 || (i14 & 3) != 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerD.g(z3, i4 & 1)) {
                        if (i17 != 0) {
                            z2 = false;
                        }
                        if (i5 != 0) {
                            objO3 = composerD.O();
                            if (objO3 == Composer.a.a()) {
                                objO3 = new Function1() { // from class: ck0.r
                                    public final Object invoke(Object obj) {
                                        return t0.W((String) obj);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            function10 = (Function1) objO3;
                        } else {
                            function10 = function6;
                        }
                        if (i7 != 0) {
                            boolean z8 = z2;
                            str3 = "";
                            z5 = z8;
                        } else {
                            z5 = z2;
                            str3 = str;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: ck0.c0
                                    public final Object invoke(Object obj) {
                                        return t0.X((String) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function11 = (Function1) objO2;
                        } else {
                            function11 = function4;
                        }
                        if (i11 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list;
                        }
                        if (i13 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: ck0.l0
                                    public final Object invoke(Object obj) {
                                        return t0.Y((List) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function12 = (Function1) objO;
                        } else {
                            function12 = function5;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                        }
                        if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        composer2 = composerD;
                        final boolean z9 = z5;
                        final boolean z10 = !z6 || z7;
                        i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return t0.Z(aVar, z10, z7, function0, z9, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composer2, 54), composer2, 6);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z4 = z9;
                        function8 = function10;
                        str2 = str3;
                        function9 = function12;
                        list2 = listEmptyList;
                        function7 = function11;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str2 = str;
                        function7 = function4;
                        list2 = list;
                        z4 = z2;
                        function8 = function6;
                        function9 = function5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: ck0.n0
                            public final Object invoke(Object obj, Object obj2) {
                                return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i13 = i3 & 1024;
                if (i13 != 0) {
                    i14 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.R(function5)) {
                        i15 = 4;
                    } else {
                        i15 = 2;
                    }
                    i14 = i2 | i15;
                } else {
                    i14 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    if (i17 != 0) {
                        z2 = false;
                    }
                    if (i5 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: ck0.r
                                public final Object invoke(Object obj) {
                                    return t0.W((String) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function10 = (Function1) objO3;
                    } else {
                        function10 = function6;
                    }
                    if (i7 != 0) {
                        boolean z11 = z2;
                        str3 = "";
                        z5 = z11;
                    } else {
                        z5 = z2;
                        str3 = str;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: ck0.c0
                                public final Object invoke(Object obj) {
                                    return t0.X((String) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function11 = (Function1) objO2;
                    } else {
                        function11 = function4;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i13 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: ck0.l0
                                public final Object invoke(Object obj) {
                                    return t0.Y((List) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function12 = (Function1) objO;
                    } else {
                        function12 = function5;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    composer2 = composerD;
                    final boolean z12 = z5;
                    final boolean z13 = !z6 || z7;
                    i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return t0.Z(aVar, z13, z7, function0, z12, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z12;
                    function8 = function10;
                    str2 = str3;
                    function9 = function12;
                    list2 = listEmptyList;
                    function7 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function7 = function4;
                    list2 = list;
                    z4 = z2;
                    function8 = function6;
                    function9 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ck0.n0
                        public final Object invoke(Object obj, Object obj2) {
                            return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 1572864;
            function6 = function3;
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.changed(str)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            i9 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i9 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            i11 = i3 & 512;
            if (i11 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.R(list)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 1024;
                if (i13 != 0) {
                    i14 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.R(function5)) {
                        i15 = 4;
                    } else {
                        i15 = 2;
                    }
                    i14 = i2 | i15;
                } else {
                    i14 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    if (i17 != 0) {
                        z2 = false;
                    }
                    if (i5 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: ck0.r
                                public final Object invoke(Object obj) {
                                    return t0.W((String) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function10 = (Function1) objO3;
                    } else {
                        function10 = function6;
                    }
                    if (i7 != 0) {
                        boolean z14 = z2;
                        str3 = "";
                        z5 = z14;
                    } else {
                        z5 = z2;
                        str3 = str;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: ck0.c0
                                public final Object invoke(Object obj) {
                                    return t0.X((String) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function11 = (Function1) objO2;
                    } else {
                        function11 = function4;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i13 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: ck0.l0
                                public final Object invoke(Object obj) {
                                    return t0.Y((List) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function12 = (Function1) objO;
                    } else {
                        function12 = function5;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    composer2 = composerD;
                    final boolean z15 = z5;
                    final boolean z16 = !z6 || z7;
                    i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return t0.Z(aVar, z16, z7, function0, z15, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z15;
                    function8 = function10;
                    str2 = str3;
                    function9 = function12;
                    list2 = listEmptyList;
                    function7 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function7 = function4;
                    list2 = list;
                    z4 = z2;
                    function8 = function6;
                    function9 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ck0.n0
                        public final Object invoke(Object obj, Object obj2) {
                            return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i13 = i3 & 1024;
            if (i13 != 0) {
                i14 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.R(function5)) {
                    i15 = 4;
                } else {
                    i15 = 2;
                }
                i14 = i2 | i15;
            } else {
                i14 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                if (i17 != 0) {
                    z2 = false;
                }
                if (i5 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: ck0.r
                            public final Object invoke(Object obj) {
                                return t0.W((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function10 = (Function1) objO3;
                } else {
                    function10 = function6;
                }
                if (i7 != 0) {
                    boolean z17 = z2;
                    str3 = "";
                    z5 = z17;
                } else {
                    z5 = z2;
                    str3 = str;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: ck0.c0
                            public final Object invoke(Object obj) {
                                return t0.X((String) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function11 = (Function1) objO2;
                } else {
                    function11 = function4;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i13 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ck0.l0
                            public final Object invoke(Object obj) {
                                return t0.Y((List) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function12 = (Function1) objO;
                } else {
                    function12 = function5;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                composer2 = composerD;
                final boolean z18 = z5;
                final boolean z19 = !z6 || z7;
                i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return t0.Z(aVar, z19, z7, function0, z18, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z18;
                function8 = function10;
                str2 = str3;
                function9 = function12;
                list2 = listEmptyList;
                function7 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function7 = function4;
                list2 = list;
                z4 = z2;
                function8 = function6;
                function9 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((196608 & i) == 0) {
            if (composerD.R(function1)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i4 |= i16;
        }
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((1572864 & i) == 0) {
                function6 = function3;
                if (composerD.R(function6)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.changed(str)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            i9 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            if (i9 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            i11 = i3 & 512;
            if (i11 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerD.R(list)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 1024;
                if (i13 != 0) {
                    i14 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerD.R(function5)) {
                        i15 = 4;
                    } else {
                        i15 = 2;
                    }
                    i14 = i2 | i15;
                } else {
                    i14 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (composerD.g(z3, i4 & 1)) {
                    if (i17 != 0) {
                        z2 = false;
                    }
                    if (i5 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: ck0.r
                                public final Object invoke(Object obj) {
                                    return t0.W((String) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function10 = (Function1) objO3;
                    } else {
                        function10 = function6;
                    }
                    if (i7 != 0) {
                        boolean z110 = z2;
                        str3 = "";
                        z5 = z110;
                    } else {
                        z5 = z2;
                        str3 = str;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: ck0.c0
                                public final Object invoke(Object obj) {
                                    return t0.X((String) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function11 = (Function1) objO2;
                    } else {
                        function11 = function4;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (i13 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: ck0.l0
                                public final Object invoke(Object obj) {
                                    return t0.Y((List) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function12 = (Function1) objO;
                    } else {
                        function12 = function5;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    composer2 = composerD;
                    final boolean z111 = z5;
                    final boolean z112 = !z6 || z7;
                    i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return t0.Z(aVar, z112, z7, function0, z111, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 6);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z111;
                    function8 = function10;
                    str2 = str3;
                    function9 = function12;
                    list2 = listEmptyList;
                    function7 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function7 = function4;
                    list2 = list;
                    z4 = z2;
                    function8 = function6;
                    function9 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ck0.n0
                        public final Object invoke(Object obj, Object obj2) {
                            return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i13 = i3 & 1024;
            if (i13 != 0) {
                i14 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.R(function5)) {
                    i15 = 4;
                } else {
                    i15 = 2;
                }
                i14 = i2 | i15;
            } else {
                i14 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                if (i17 != 0) {
                    z2 = false;
                }
                if (i5 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: ck0.r
                            public final Object invoke(Object obj) {
                                return t0.W((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function10 = (Function1) objO3;
                } else {
                    function10 = function6;
                }
                if (i7 != 0) {
                    boolean z113 = z2;
                    str3 = "";
                    z5 = z113;
                } else {
                    z5 = z2;
                    str3 = str;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: ck0.c0
                            public final Object invoke(Object obj) {
                                return t0.X((String) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function11 = (Function1) objO2;
                } else {
                    function11 = function4;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i13 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ck0.l0
                            public final Object invoke(Object obj) {
                                return t0.Y((List) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function12 = (Function1) objO;
                } else {
                    function12 = function5;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                composer2 = composerD;
                final boolean z114 = z5;
                final boolean z115 = !z6 || z7;
                i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return t0.Z(aVar, z115, z7, function0, z114, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z114;
                function8 = function10;
                str2 = str3;
                function9 = function12;
                list2 = listEmptyList;
                function7 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function7 = function4;
                list2 = list;
                z4 = z2;
                function8 = function6;
                function9 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 1572864;
        function6 = function3;
        i7 = i3 & 128;
        if (i7 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.changed(str)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i4 |= i8;
        }
        i9 = i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
        if (i9 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerD.R(function4)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i4 |= i10;
        }
        i11 = i3 & 512;
        if (i11 != 0) {
            if ((i & 805306368) == 0) {
                if (composerD.R(list)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i13 = i3 & 1024;
            if (i13 != 0) {
                i14 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerD.R(function5)) {
                    i15 = 4;
                } else {
                    i15 = 2;
                }
                i14 = i2 | i15;
            } else {
                i14 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (composerD.g(z3, i4 & 1)) {
                if (i17 != 0) {
                    z2 = false;
                }
                if (i5 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: ck0.r
                            public final Object invoke(Object obj) {
                                return t0.W((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function10 = (Function1) objO3;
                } else {
                    function10 = function6;
                }
                if (i7 != 0) {
                    boolean z116 = z2;
                    str3 = "";
                    z5 = z116;
                } else {
                    z5 = z2;
                    str3 = str;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: ck0.c0
                            public final Object invoke(Object obj) {
                                return t0.X((String) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function11 = (Function1) objO2;
                } else {
                    function11 = function4;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (i13 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ck0.l0
                            public final Object invoke(Object obj) {
                                return t0.Y((List) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function12 = (Function1) objO;
                } else {
                    function12 = function5;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                composer2 = composerD;
                final boolean z117 = z5;
                final boolean z118 = !z6 || z7;
                i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return t0.Z(aVar, z118, z7, function0, z117, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 6);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z117;
                function8 = function10;
                str2 = str3;
                function9 = function12;
                list2 = listEmptyList;
                function7 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function7 = function4;
                list2 = list;
                z4 = z2;
                function8 = function6;
                function9 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i13 = i3 & 1024;
        if (i13 != 0) {
            i14 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerD.R(function5)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i14 = i2 | i15;
        } else {
            i14 = i2;
        }
        if ((i4 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (composerD.g(z3, i4 & 1)) {
            if (i17 != 0) {
                z2 = false;
            }
            if (i5 != 0) {
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: ck0.r
                        public final Object invoke(Object obj) {
                            return t0.W((String) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                function10 = (Function1) objO3;
            } else {
                function10 = function6;
            }
            if (i7 != 0) {
                boolean z119 = z2;
                str3 = "";
                z5 = z119;
            } else {
                z5 = z2;
                str3 = str;
            }
            if (i9 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: ck0.c0
                        public final Object invoke(Object obj) {
                            return t0.X((String) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                function11 = (Function1) objO2;
            } else {
                function11 = function4;
            }
            if (i11 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (i13 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ck0.l0
                        public final Object invoke(Object obj) {
                            return t0.Y((List) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function12 = (Function1) objO;
            } else {
                function12 = function5;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1351441893, i4, i14, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar (ChatFeedInputBar.kt:60)");
            }
            if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatSubmitted) {
                z7 = true;
            } else {
                z7 = false;
            }
            composer2 = composerD;
            final boolean z1110 = z5;
            final boolean z1111 = !z6 || z7;
            i0(s1.v.e(-472041738, true, new Function3() { // from class: ck0.m0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return t0.Z(aVar, z1111, z7, function0, z1110, attachmentConfiguration, function2, function1, listEmptyList, function10, str3, function11, function12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z4 = z1110;
            function8 = function10;
            str2 = str3;
            function9 = function12;
            list2 = listEmptyList;
            function7 = function11;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = str;
            function7 = function4;
            list2 = list;
            z4 = z2;
            function8 = function6;
            function9 = function5;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.n0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.a0(aVar, attachmentConfiguration, function2, function0, z4, function1, function8, str2, function7, list2, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar, boolean z, boolean z2, Function0 function0, boolean z3, AttachmentConfiguration attachmentConfiguration, Function2 function2, Function0 function1, List list, Function1 function3, String str, Function1 function4, Function1 function5, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$InputBarContainer");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-472041738, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBar.<anonymous> (ChatFeedInputBar.kt:66)");
            }
            if (aVar == com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.Closed) {
                composer.v(1634425168);
                g0(composer, 0);
                composer.t();
            } else if (z) {
                composer.v(1634426972);
                l0(z2, function0, composer, 0);
                composer.t();
            } else {
                composer.v(1634430319);
                C(false, z3, attachmentConfiguration, function2, function1, list, function3, str, function4, function5, composer, 0, 1);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar, AttachmentConfiguration attachmentConfiguration, Function2 function2, Function0 function0, boolean z, Function0 function1, Function1 function3, String str, Function1 function4, List list, Function1 function5, int i, int i2, int i3, Composer composer, int i4) {
        V(aVar, attachmentConfiguration, function2, function0, z, function1, function3, str, function4, list, function5, composer, k1.k2.a(i | 1), k1.k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void b0(final AttachmentConfiguration attachmentConfiguration, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Composer composerD = composer.D(-458277237);
        if ((i & 6) == 0) {
            i2 = (composerD.R(attachmentConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-458277237, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBarPlaceholder (ChatFeedInputBar.kt:283)");
            }
            i0(s1.v.e(-1258449136, true, new Function3() { // from class: ck0.o0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return t0.c0(attachmentConfiguration, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.f0(attachmentConfiguration, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(AttachmentConfiguration attachmentConfiguration, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$InputBarContainer");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1258449136, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ChatFeedInputBarPlaceholder.<anonymous> (ChatFeedInputBar.kt:285)");
            }
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function2() { // from class: ck0.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.d0((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: ck0.s
                    public final Object invoke() {
                        return t0.e0();
                    }
                };
                composer.I(objO2);
            }
            C(false, false, attachmentConfiguration, function2, (Function0) objO2, CollectionsKt.emptyList(), null, null, null, null, composer, 224310, 960);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(AttachmentConfiguration attachmentConfiguration, int i, Composer composer, int i2) {
        b0(attachmentConfiguration, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void g0(Composer composer, final int i) {
        Composer composerD = composer.D(-316442264);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-316442264, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.CloseConversationMessage (ChatFeedInputBar.kt:101)");
            }
            ((kj0.l) composerD.p(k1.g2.c())).c(b2.a.w(), composerD, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.r0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.h0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(int i, Composer composer, int i2) {
        g0(composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void i0(final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-567198776);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-567198776, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputBarContainer (ChatFeedInputBar.kt:85)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: ck0.e0
                    public final Object invoke(Object obj) {
                        return t0.j0((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null);
            int i3 = ((i2 << 9) & 7168) | 432;
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.e(), y1.e.a.i(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            function3.invoke(f3.a, composerD, Integer.valueOf(((i3 >> 6) & 112) | 6));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.k0(function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.B0(f0Var, true);
        d3.d0.C0(f0Var, 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(Function3 function3, int i, Composer composer, int i2) {
        i0(function3, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void l0(final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-103277628);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-103277628, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.PreChatRequiredButton (ChatFeedInputBar.kt:123)");
            }
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            k1.o1 o1Var = (k1.o1) objO;
            n0(o1Var, !m0(o1Var) ? z : true);
            Modifier.a aVar = Modifier.a;
            u7 u7Var = u7.a;
            int i3 = u7.b;
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(androidx.compose.foundation.h.d(aVar, pk0.k.j(u7Var, composerD, i3).getChatFeed().getChatBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), pk0.a.c.a.b());
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierN);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            String strA = b3.h.a(kj0.h.s, composerD, 0);
            boolean z2 = !m0(o1Var);
            long prechatButton = pk0.k.j(u7Var, composerD, i3).getPreChat().getPrechatButton();
            long prechatButtonText = pk0.k.j(u7Var, composerD, i3).getPreChat().getPrechatButtonText();
            g1.s0 s0Var = g1.s0.a;
            int i4 = g1.s0.r;
            k1.d.d(null, strA, false, new g1.r0(prechatButton, prechatButtonText, s0Var.a(composerD, i4).e(), s0Var.a(composerD, i4).f(), (DefaultConstructorMarker) null), u7Var.e(composerD, i3).A(), null, androidx.compose.foundation.u.a(pk0.a.f.a.a(), pk0.k.j(u7Var, composerD, i3).getCommon().getButtonBorder()), z2, null, function0, composerD, (i2 << 24) & 1879048192, 293);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.q0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.o0(z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m0(k1.o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void n0(k1.o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(boolean z, Function0 function0, int i, Composer composer, int i2) {
        l0(z, function0, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void p0(final boolean z, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final boolean z2;
        final Function0<Unit> function1;
        Composer composerD = composer.D(-774003826);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-774003826, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.SendButton (ChatFeedInputBar.kt:259)");
            }
            z2 = z;
            function1 = function0;
            g7.c(function1, androidx.compose.foundation.layout.o2.p(Modifier.a, 0.0f, pk0.a.c.a.e(), 1, (Object) null), z2, (c7) null, (e0.m) null, (androidx.compose.ui.graphics.x1) null, s1.v.e(1236560688, true, new Function2() { // from class: ck0.j0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.q0(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 1572912 | ((i2 << 6) & 896), 56);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            z2 = z;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.k0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.r0(z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(boolean z, Composer composer, int i) {
        long iconDisabled;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1236560688, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.SendButton.<anonymous> (ChatFeedInputBar.kt:265)");
            }
            if (z) {
                composer.v(445007150);
                iconDisabled = pk0.k.j(u7.a, composer, u7.b).getCommon().getIconBackground();
                composer.t();
            } else {
                composer.v(445080496);
                iconDisabled = pk0.k.j(u7.a, composer, u7.b).getCommon().getIconDisabled();
                composer.t();
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).F(composer, 0), b3.h.a(kj0.h.M, composer, 0), androidx.compose.foundation.layout.o2.n(androidx.compose.foundation.h.c(g3.r(Modifier.a, pk0.a.b.a.b()), iconDisabled, n0.h.g()), pk0.a.c.a.e()), C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getIconForeground(), pk0.k.k(u7Var, composer, i2).F(composer, 0)), composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(boolean z, Function0 function0, int i, Composer composer, int i2) {
        p0(z, function0, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
