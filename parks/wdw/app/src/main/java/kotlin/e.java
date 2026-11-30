package kotlin;

import androidx.lifecycle.e0;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.ui.navigation.SMIDestination;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.a2;
import u8.k1;
import u8.n0;
import u8.o2;
import u8.y1;
import u8.z1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0014J\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\u0018¨\u0006\""}, d2 = {"Lyk0/e;", "Lyk0/b;", "Lvl0/e;", "Lu8/n0;", "navController", "Lkotlin/Function0;", "", "onExit", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "debounceInterval", "<init>", "(Lu8/n0;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/e0;J)V", "", "inclusive", "Lu8/y1;", "p", "(Z)Lu8/y1;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "()V", "", "entryId", "a", "(Ljava/lang/String;)V", "Lvl0/a;", "mode", "b", "(Lvl0/a;)V", "u", "v", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "attachmentId", "t", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatNavigation.kt\ncom/salesforce/android/smi/ui/internal/navigation/ChatNavigation\n+ 2 NavDestination.android.kt\nandroidx/navigation/NavDestination$Companion\n*L\n1#1,60:1\n507#2:61\n507#2:62\n507#2:63\n507#2:64\n507#2:65\n*S KotlinDebug\n*F\n+ 1 ChatNavigation.kt\ncom/salesforce/android/smi/ui/internal/navigation/ChatNavigation\n*L\n22#1:61\n23#1:62\n24#1:63\n25#1:64\n26#1:65\n*E\n"})
public final class e extends b implements p001vl0.e {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p001vl0.a.values().length];
            try {
                iArr[p001vl0.a.ConversationStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p001vl0.a.SessionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p001vl0.a.SubmissionReceipt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull n0 n0Var, @NotNull Function0<Unit> function0, @NotNull e0 e0Var, long j) {
        super(n0Var, e0Var, function0, j);
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        Intrinsics.checkNotNullParameter(function0, "onExit");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
    }

    private final y1 p(final boolean inclusive) {
        return a2.a(new Function1() { // from class: yk0.c
            public final Object invoke(Object obj) {
                return e.q(this.a, inclusive, (z1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(e eVar, final boolean z, z1 z1Var) {
        Intrinsics.checkNotNullParameter(z1Var, "$this$navOptions");
        z1Var.d(true);
        z1Var.g(false);
        z1Var.c(eVar.g().p(), new Function1() { // from class: yk0.d
            public final Object invoke(Object obj) {
                return e.r(z, (o2) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(boolean z, o2 o2Var) {
        Intrinsics.checkNotNullParameter(o2Var, "$this$popUpTo");
        o2Var.d(false);
        o2Var.c(z);
        return Unit.INSTANCE;
    }

    @Override // p001vl0.e
    public void a(@Nullable String entryId) {
        j(new SMIDestination.ChatFeed(entryId), p(true));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // p001vl0.e
    public void b(@NotNull p001vl0.a mode) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = a.a[mode.ordinal()];
        if (i == 1) {
            j(new SMIDestination.PreChat(mode), p(false));
        } else {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            b.k(this, new SMIDestination.PreChat(mode), null, 2, null);
        }
    }

    public void s() {
        k1 k1VarF;
        k1 k1VarF2;
        k1 k1VarF3;
        k1 k1VarF4;
        k1 k1VarF5 = f();
        if ((k1VarF5 == null || !k1.f.f(k1VarF5, Reflection.getOrCreateKotlinClass(SMIDestination.AttachmentViewer.class))) && (((k1VarF = f()) == null || !k1.f.f(k1VarF, Reflection.getOrCreateKotlinClass(SMIDestination.Form.class))) && (((k1VarF2 = f()) == null || !k1.f.f(k1VarF2, Reflection.getOrCreateKotlinClass(SMIDestination.b.a.class))) && (((k1VarF3 = f()) == null || !k1.f.f(k1VarF3, Reflection.getOrCreateKotlinClass(SMIDestination.b.C0008b.class))) && ((k1VarF4 = f()) == null || !k1.f.f(k1VarF4, Reflection.getOrCreateKotlinClass(SMIDestination.b.class))))))) {
            l();
        } else {
            j(new SMIDestination.ChatFeed((String) null, 1, (DefaultConstructorMarker) null), p(true));
        }
    }

    public void t(@Nullable String attachmentId) {
        b.k(this, new SMIDestination.AttachmentViewer(attachmentId), null, 2, null);
    }

    public void u(@Nullable String entryId) {
        b.k(this, new SMIDestination.Form(entryId), null, 2, null);
    }

    public void v() {
        b.k(this, SMIDestination.b.a.INSTANCE, null, 2, null);
    }

    public void w() {
        b.k(this, SMIDestination.b.C0008b.INSTANCE, null, 2, null);
    }
}
