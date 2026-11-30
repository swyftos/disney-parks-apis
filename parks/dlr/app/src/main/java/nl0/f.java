package nl0;

import android.os.Handler;
import android.os.Looper;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0002\u0011\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b \u0010&¨\u0006("}, d2 = {"Lnl0/f;", "Lol0/a$a;", "Lnl0/f$b;", "fragmentSetChangedCallback", "<init>", "(Lnl0/f$b;)V", "Lnl0/g;", "fragment", Utils.Str.EMPTY_STRING, "e", "(Lnl0/g;)Z", "isVisible", "f", "(Lnl0/g;Z)Z", Utils.Str.EMPTY_STRING, "b", "()V", "a", "Lnl0/f$b;", "Z", "getActivityTransitionInProgress", "()Z", "setActivityTransitionInProgress", "(Z)V", "activityTransitionInProgress", "Ljava/util/LinkedList;", "c", "Ljava/util/LinkedList;", "getPendingFragmentStarts", "()Ljava/util/LinkedList;", "pendingFragmentStarts", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "handler", Utils.Str.EMPTY_STRING, "Lnl0/g$a;", "Ljava/util/Set;", "()Ljava/util/Set;", "visibleFragments", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nFragmentState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentState.kt\nio/heap/autocapture/capture/util/FragmentState\n+ 2 UnsafeRun.kt\nio/heap/autocapture/util/UnsafeRunKt\n*L\n1#1,196:1\n35#2,13:197\n35#2,13:210\n35#2,13:223\n35#2,13:236\n35#2,13:249\n*S KotlinDebug\n*F\n+ 1 FragmentState.kt\nio/heap/autocapture/capture/util/FragmentState\n*L\n39#1:197,13\n54#1:210,13\n97#1:223,13\n107#1:236,13\n117#1:249,13\n*E\n"})
public final class f implements ol0.a.InterfaceC0041a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final f g = new f(e.INSTANCE.a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b fragmentSetChangedCallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean activityTransitionInProgress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final LinkedList<g> pendingFragmentStarts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Handler handler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Set<g.ComponentData> visibleFragments;

    /* JADX INFO: renamed from: nl0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnl0/f$a;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lnl0/f;", "INSTANCE", "Lnl0/f;", "a", "()Lnl0/f;", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a() {
            return f.g;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnl0/f$b;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "Lnl0/g$a;", "visibleFragments", Utils.Str.EMPTY_STRING, "c", "(Ljava/util/Set;)V", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface b {
        void c(@NotNull Set<g.ComponentData> visibleFragments);
    }

    public f(@NotNull b fragmentSetChangedCallback) {
        Intrinsics.checkNotNullParameter(fragmentSetChangedCallback, "fragmentSetChangedCallback");
        this.fragmentSetChangedCallback = fragmentSetChangedCallback;
        this.pendingFragmentStarts = new LinkedList<>();
        this.handler = new Handler(Looper.getMainLooper());
        this.visibleFragments = new LinkedHashSet();
    }

    private final boolean e(g fragment) {
        if (fragment.f()) {
            return fragment.g() && fragment.e();
        }
        return fragment.h() && fragment.e();
    }

    private final boolean f(g fragment, boolean isVisible) {
        return isVisible ? this.visibleFragments.add(fragment.a()) : this.visibleFragments.remove(fragment.a());
    }

    static /* synthetic */ boolean g(f fVar, g gVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = fVar.e(gVar);
        }
        return fVar.f(gVar, z);
    }

    @Override // ol0.a.InterfaceC0041a
    public void a() {
        this.activityTransitionInProgress = false;
        g gVarPoll = this.pendingFragmentStarts.poll();
        while (gVarPoll != null) {
            if (g(this, gVarPoll, false, 2, null)) {
                this.fragmentSetChangedCallback.c(this.visibleFragments);
            }
            gVarPoll = this.pendingFragmentStarts.poll();
        }
    }

    @Override // ol0.a.InterfaceC0041a
    public void b() {
        this.activityTransitionInProgress = true;
    }

    @NotNull
    public final Set<g.ComponentData> d() {
        return this.visibleFragments;
    }
}
