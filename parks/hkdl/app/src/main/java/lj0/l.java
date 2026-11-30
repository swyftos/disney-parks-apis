package lj0;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.lifecycle.e0;
import androidx.navigation.m2;
import androidx.navigation.v1;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.twobigears.audio360.AudioEngine;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import q5.p;
import q8.t;
import qk0.SMIColorSchemes;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001!B\u008b\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\"\b\u0002\u0010\u0016\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b'\u0010\"J\u0010\u0010(\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b(\u0010\u001eJ\u0010\u0010)\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b)\u0010\u001eJ\u001a\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b+\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00109\u001a\u0004\b5\u0010:R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b1\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b-\u0010>\u001a\u0004\b;\u0010?R1\u0010\u0016\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b3\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bD\u0010F\u001a\u0004\b/\u0010G¨\u0006H"}, d2 = {"Llj0/l;", "Lsk0/e;", "Landroidx/navigation/v1;", "navController", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function0;", "", "onExit", "Lkj0/j;", "uiConfiguration", "Lrh0/e;", "coreClient", "Lrh0/d;", "conversationClient", "Lqk0/e;", "colorsOverride", "Lpk0/b;", "iconsOverride", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFieldValueProvider", "Lkj0/l;", "viewComponents", "", "animationDuration", "<init>", "(Landroidx/navigation/v1;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function0;Lkj0/j;Lrh0/e;Lrh0/d;Lqk0/e;Lpk0/b;Lkotlin/jvm/functions/Function1;Lkj0/l;I)V", "l", "()V", "", "entryId", "a", "(Ljava/lang/String;)V", "Lsk0/a;", "mode", "b", "(Lsk0/a;)V", "n", "o", "p", "attachmentId", "m", "Landroidx/navigation/v1;", "h", "()Landroidx/navigation/v1;", "c", "Landroidx/lifecycle/e0;", "d", "Lkj0/j;", "j", "()Lkj0/j;", "e", "Lrh0/e;", "f", "()Lrh0/e;", "Lrh0/d;", "()Lrh0/d;", "g", "Lqk0/e;", "()Lqk0/e;", "Lpk0/b;", "()Lpk0/b;", "i", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lkj0/l;", "k", "()Lkj0/l;", "I", "()I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l implements p000sk0.e {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;
    private final /* synthetic */ kotlin.e a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final v1 navController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final e0 lifecycleOwner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final kj0.j uiConfiguration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final rh0.e coreClient;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final rh0.d conversationClient;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SMIColorSchemes colorsOverride;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final pk0.b iconsOverride;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Function1<List<? extends PreChatField>, List<PreChatField>> preChatFieldValueProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final kj0.l viewComponents;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int animationDuration;

    /* JADX INFO: renamed from: lj0.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0083\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132 \u0010\u0018\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\"\u0010#R\u001a\u0010'\u001a\u0004\u0018\u00010$*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Llj0/l$a;", "", "<init>", "()V", "Landroidx/navigation/v1;", "navController", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function0;", "", "onExit", "Lkj0/j;", "uiConfiguration", "Lrh0/e;", "coreClient", "Lrh0/d;", "conversationClient", "Lqk0/e;", "colorsOverride", "Lpk0/b;", "iconsOverride", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFieldValueProvider", "Lkj0/l;", "viewComponents", "Llj0/l;", "c", "(Landroidx/navigation/v1;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function0;Lkj0/j;Lrh0/e;Lrh0/d;Lqk0/e;Lpk0/b;Lkotlin/jvm/functions/Function1;Lkj0/l;Landroidx/compose/runtime/Composer;II)Llj0/l;", "Landroid/content/Context;", "context", "Lcom/salesforce/android/smi/ui/a;", "uiClient", "b", "(Landroid/content/Context;Lcom/salesforce/android/smi/ui/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Llj0/l;", "Llj0/h;", "a", "(Lcom/salesforce/android/smi/ui/a;)Llj0/h;", "asInternal", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSMIGlobalState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SMIGlobalState.kt\ncom/salesforce/android/smi/ui/internal/SMIGlobalState$Factory\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n75#2:97\n1282#3,6:98\n*S KotlinDebug\n*F\n+ 1 SMIGlobalState.kt\ncom/salesforce/android/smi/ui/internal/SMIGlobalState$Factory\n*L\n43#1:97\n70#1:98,6\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final h a(com.salesforce.android.smi.ui.a aVar) {
            if (aVar instanceof h) {
                return (h) aVar;
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0050 A[PHI: r3
  0x0050: PHI (r3v10 qk0.e) = (r3v8 qk0.e), (r3v11 qk0.e) binds: [B:12:0x004e, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x006c  */
        /* JADX WARN: Code duplicated, block: B:24:0x006e  */
        /* JADX WARN: Code duplicated, block: B:27:0x007a  */
        /* JADX WARN: Code duplicated, block: B:30:0x0083  */
        /* JADX WARN: Code duplicated, block: B:33:0x0088 A[PHI: r7
  0x0088: PHI (r7v12 kotlin.jvm.functions.Function1<? super java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>, ? extends java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>>) = 
  (r7v9 kotlin.jvm.functions.Function1<? super java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>, ? extends java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>>)
  (r7v13 kotlin.jvm.functions.Function1<? super java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>, ? extends java.util.List<? extends com.salesforce.android.smi.network.data.domain.prechat.PreChatField>>)
 binds: [B:32:0x0086, B:28:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:34:0x008a  */
        /* JADX WARN: Code duplicated, block: B:37:0x0096  */
        /* JADX WARN: Code duplicated, block: B:40:0x009f  */
        /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[PHI: r13
  0x00a4: PHI (r13v12 kj0.l) = (r13v9 kj0.l), (r13v13 kj0.l) binds: [B:42:0x00a2, B:38:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
        private final l c(v1 v1Var, e0 e0Var, Function0<Unit> function0, kj0.j jVar, rh0.e eVar, rh0.d dVar, SMIColorSchemes sMIColorSchemes, pk0.b bVar, Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> function1, kj0.l lVar, Composer composer, int i, int i2) {
            SMIColorSchemes sMIColorSchemes2;
            boolean z;
            boolean z2;
            Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> function2;
            boolean z3;
            kj0.l lVar2;
            boolean z4;
            Object objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1793338402, i, i2, "com.salesforce.android.smi.ui.internal.SMIGlobalState.Factory.rememberGlobalState (SMIGlobalState.kt:69)");
            }
            boolean zChanged = composer.changed(v1Var) | composer.changed(e0Var) | composer.changed(jVar) | composer.changed(eVar) | composer.changed(dVar);
            if (((3670016 & i) ^ 1572864) > 1048576) {
                sMIColorSchemes2 = sMIColorSchemes;
                if (composer.changed(sMIColorSchemes2)) {
                    z = true;
                }
                boolean z5 = zChanged | z;
                if (((29360128 & i) ^ 12582912) <= 8388608 && composer.changed(bVar)) {
                    z2 = true;
                } else if ((12582912 & i) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z6 = z5 | z2;
                if (((234881024 & i) ^ 100663296) > 67108864) {
                    function2 = function1;
                    if (!composer.changed(function2)) {
                        z3 = true;
                    }
                    boolean z7 = z6 | z3;
                    if (((1879048192 & i) ^ 805306368) > 536870912) {
                        lVar2 = lVar;
                        if (!composer.changed(lVar2)) {
                        }
                        z4 = z7 | z;
                        objO = composer.O();
                        if (z4 || objO == Composer.a.a()) {
                            l lVar3 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                            composer.I(lVar3);
                            objO = lVar3;
                        }
                        l lVar4 = (l) objO;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        return lVar4;
                    }
                    lVar2 = lVar;
                    boolean z8 = (i & 805306368) == 536870912;
                    z4 = z7 | z8;
                    objO = composer.O();
                    if (z4) {
                        l lVar5 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar5);
                        objO = lVar5;
                    } else {
                        l lVar6 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar6);
                        objO = lVar6;
                    }
                    l lVar7 = (l) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return lVar7;
                }
                function2 = function1;
                if ((100663296 & i) == 67108864) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z9 = z6 | z3;
                if (((1879048192 & i) ^ 805306368) > 536870912) {
                    lVar2 = lVar;
                    if (!composer.changed(lVar2)) {
                    }
                    z4 = z9 | z8;
                    objO = composer.O();
                    if (z4) {
                        l lVar8 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar8);
                        objO = lVar8;
                    } else {
                        l lVar9 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar9);
                        objO = lVar9;
                    }
                    l lVar10 = (l) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return lVar10;
                }
                lVar2 = lVar;
                if ((i & 805306368) == 536870912) {
                }
                z4 = z9 | z8;
                objO = composer.O();
                if (z4) {
                    l lVar11 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar11);
                    objO = lVar11;
                } else {
                    l lVar12 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar12);
                    objO = lVar12;
                }
                l lVar13 = (l) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return lVar13;
            }
            sMIColorSchemes2 = sMIColorSchemes;
            if ((1572864 & i) == 1048576) {
                z = true;
            } else {
                z = false;
            }
            boolean z10 = zChanged | z;
            if (((29360128 & i) ^ 12582912) <= 8388608) {
            }
            if ((12582912 & i) == 8388608) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z11 = z10 | z2;
            if (((234881024 & i) ^ 100663296) > 67108864) {
                function2 = function1;
                if (!composer.changed(function2)) {
                    z3 = true;
                }
                boolean z12 = z11 | z3;
                if (((1879048192 & i) ^ 805306368) > 536870912) {
                    lVar2 = lVar;
                    if (!composer.changed(lVar2)) {
                    }
                    z4 = z12 | z8;
                    objO = composer.O();
                    if (z4) {
                        l lVar14 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar14);
                        objO = lVar14;
                    } else {
                        l lVar15 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                        composer.I(lVar15);
                        objO = lVar15;
                    }
                    l lVar16 = (l) objO;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    return lVar16;
                }
                lVar2 = lVar;
                if ((i & 805306368) == 536870912) {
                }
                z4 = z12 | z8;
                objO = composer.O();
                if (z4) {
                    l lVar17 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar17);
                    objO = lVar17;
                } else {
                    l lVar18 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar18);
                    objO = lVar18;
                }
                l lVar19 = (l) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return lVar19;
            }
            function2 = function1;
            if ((100663296 & i) == 67108864) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z13 = z11 | z3;
            if (((1879048192 & i) ^ 805306368) > 536870912) {
                lVar2 = lVar;
                if (!composer.changed(lVar2)) {
                }
                z4 = z13 | z8;
                objO = composer.O();
                if (z4) {
                    l lVar110 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar110);
                    objO = lVar110;
                } else {
                    l lVar111 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                    composer.I(lVar111);
                    objO = lVar111;
                }
                l lVar112 = (l) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return lVar112;
            }
            lVar2 = lVar;
            if ((i & 805306368) == 536870912) {
            }
            z4 = z13 | z8;
            objO = composer.O();
            if (z4) {
                l lVar113 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                composer.I(lVar113);
                objO = lVar113;
            } else {
                l lVar114 = new l(v1Var, e0Var, function0, jVar, eVar, dVar, sMIColorSchemes2, bVar, function2, lVar2, 0, 1024, null);
                composer.I(lVar114);
                objO = lVar114;
            }
            l lVar115 = (l) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return lVar115;
        }

        public final l b(Context context, com.salesforce.android.smi.ui.a aVar, Function0<Unit> function0, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aVar, "uiClient");
            Intrinsics.checkNotNullParameter(function0, "onExit");
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-928925791, i, -1, "com.salesforce.android.smi.ui.internal.SMIGlobalState.Factory.rememberGlobalState (SMIGlobalState.kt:40)");
            }
            v1 v1VarA = t.a(new m2[0], composer, 0);
            e0 e0Var = (e0) composer.p(p.c());
            kj0.j configuration = aVar.getConfiguration();
            rh0.e eVarC = aVar.c(context);
            rh0.d dVarB = aVar.b(context);
            h hVarA = a(aVar);
            SMIColorSchemes colorsOverride = hVarA != null ? hVarA.getColorsOverride() : null;
            h hVarA2 = a(aVar);
            l lVarC = c(v1VarA, e0Var, function0, configuration, eVarC, dVarB, colorsOverride, hVarA2 != null ? hVarA2.getIconsOverride() : null, aVar.e(), aVar.d(), composer, i & 896, (i >> 9) & 14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return lVarC;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l(v1 v1Var, e0 e0Var, Function0<Unit> function0, kj0.j jVar, rh0.e eVar, rh0.d dVar, SMIColorSchemes sMIColorSchemes, pk0.b bVar, Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> function1, kj0.l lVar, int i) {
        this.a = new kotlin.e(v1Var, function0, e0Var, 200L);
        this.navController = v1Var;
        this.lifecycleOwner = e0Var;
        this.uiConfiguration = jVar;
        this.coreClient = eVar;
        this.conversationClient = dVar;
        this.colorsOverride = sMIColorSchemes;
        this.iconsOverride = bVar;
        this.preChatFieldValueProvider = function1;
        this.viewComponents = lVar;
        this.animationDuration = i;
    }

    @Override // p000sk0.e
    public void a(String entryId) {
        this.a.a(entryId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // p000sk0.e
    public void b(p000sk0.a mode) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.a.b(mode);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getAnimationDuration() {
        return this.animationDuration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SMIColorSchemes getColorsOverride() {
        return this.colorsOverride;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final rh0.d getConversationClient() {
        return this.conversationClient;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final rh0.e getCoreClient() {
        return this.coreClient;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final pk0.b getIconsOverride() {
        return this.iconsOverride;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final v1 getNavController() {
        return this.navController;
    }

    public final Function1<List<? extends PreChatField>, List<PreChatField>> i() {
        return this.preChatFieldValueProvider;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final kj0.j getUiConfiguration() {
        return this.uiConfiguration;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final kj0.l getViewComponents() {
        return this.viewComponents;
    }

    public void l() {
        this.a.s();
    }

    public void m(String attachmentId) {
        this.a.t(attachmentId);
    }

    public void n(String entryId) {
        this.a.u(entryId);
    }

    public void o() {
        this.a.v();
    }

    public void p() {
        this.a.w();
    }

    /* synthetic */ l(v1 v1Var, e0 e0Var, Function0 function0, kj0.j jVar, rh0.e eVar, rh0.d dVar, SMIColorSchemes sMIColorSchemes, pk0.b bVar, Function1 function1, kj0.l lVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(v1Var, e0Var, function0, jVar, eVar, dVar, (i2 & 64) != 0 ? null : sMIColorSchemes, bVar, (i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0 ? null : function1, lVar, (i2 & 1024) != 0 ? 500 : i);
    }
}
