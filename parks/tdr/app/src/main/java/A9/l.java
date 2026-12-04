package A9;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: NoticeSnackbarManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"¨\u0006$"}, d2 = {"LA9/l;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lza/G;", "h", "()V", "Landroid/view/View;", "view", "g", "(Landroid/view/View;)V", "LA9/a;", "newNotice", "f", "(LA9/a;)V", "e", "d", "c", "b", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljava/util/List;", "noticeDataList", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "viewRef", "LA9/a;", "currentNotice", "LA9/n;", "LA9/n;", "olcSnackbar", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<A9.a> noticeDataList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private WeakReference<View> viewRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private A9.a currentNotice;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private n olcSnackbar;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((A9.a) t).getPriority()), Integer.valueOf(((A9.a) t2).getPriority()));
        }
    }

    public l(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.noticeDataList = new ArrayList();
    }

    private final void h() {
        View view;
        if (this.noticeDataList.isEmpty()) {
            this.currentNotice = null;
            return;
        }
        WeakReference<View> weakReference = this.viewRef;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return;
        }
        final A9.a aVar = (A9.a) C1321q.l0(this.noticeDataList);
        n nVarB = n.INSTANCE.b(view, aVar);
        this.olcSnackbar = nVarB;
        if (nVarB != null) {
            nVarB.c0(new Ka.a() { // from class: A9.k
                @Override // Ka.a
                public final Object invoke() {
                    return l.i(this.a, aVar);
                }
            });
        }
        n nVar = this.olcSnackbar;
        if (nVar != null) {
            nVar.Q();
        }
        this.currentNotice = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(l lVar, A9.a aVar) {
        lVar.noticeDataList.remove(aVar);
        if (lVar.noticeDataList.isEmpty()) {
            lVar.currentNotice = null;
            n nVar = lVar.olcSnackbar;
            if (nVar != null) {
                nVar.r();
            }
            lVar.olcSnackbar = null;
        } else {
            lVar.h();
        }
        return G.a;
    }

    public final void b() {
        List<A9.a> list = this.noticeDataList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            A9.a aVar = (A9.a) obj;
            if (!(aVar instanceof A9.a.ErrorNotice) && !(aVar instanceof A9.a.GpsNotice) && !(aVar instanceof A9.a.GpsNoticeSmartCheckIn) && !(aVar instanceof A9.a.BluetoothNotice)) {
                arrayList.add(obj);
            }
        }
        this.noticeDataList = C1321q.e1(arrayList);
    }

    public final void c() {
        A9.a aVar = this.currentNotice;
        if (aVar != null && aVar.h()) {
            n nVar = this.olcSnackbar;
            if (nVar != null) {
                nVar.r();
            }
            this.olcSnackbar = null;
        }
        d();
        e();
    }

    public final void d() {
        List<A9.a> list = this.noticeDataList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((A9.a) obj).h()) {
                arrayList.add(obj);
            }
        }
        this.noticeDataList = C1321q.e1(arrayList);
    }

    public final void e() {
        h();
    }

    public final void f(A9.a newNotice) {
        boolean z;
        C1346t.f(newNotice, "newNotice");
        List<A9.a> list = this.noticeDataList;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((A9.a) it.next()) instanceof A9.a.GpsNotice) {
                z = true;
                break;
            }
        }
        if ((newNotice instanceof A9.a.GpsNotice) && z) {
            return;
        }
        this.noticeDataList.add(0, newNotice);
        List<A9.a> list2 = this.noticeDataList;
        if (list2.size() > 1) {
            C1321q.A(list2, new a());
        }
        int priority = newNotice.getPriority();
        A9.a aVar = this.currentNotice;
        if (priority <= (aVar != null ? aVar.getPriority() : Integer.MAX_VALUE)) {
            h();
        }
    }

    public final void g(View view) {
        if (view != null) {
            this.viewRef = new WeakReference<>(view);
        }
    }
}
