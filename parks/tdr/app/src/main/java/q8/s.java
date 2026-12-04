package Q8;

import L8.Y;
import U7.C1940p;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p079za.G;
import p079za.InterfaceC1967g;
import x7.J4;

/* JADX INFO: compiled from: ContentTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J?\u0010#\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180!H\u0004¢\u0006\u0004\b#\u0010$R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010@R\u001c\u0010\\\u001a\u00020W8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00180]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00180]8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006e"}, d2 = {"LQ8/s;", "Le7/b;", "<init>", "()V", "Ljava/util/Date;", "targetDate", "Lw8/b;", "N", "(Ljava/util/Date;)Lw8/b;", "LB8/b;", "actionError", "", "a0", "(LB8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "description", "buttonLabel", "LL8/Y$b;", "buttonType", "Lkotlin/Function1;", "onClickListener", "J", "(Ljava/lang/String;Ljava/lang/String;LL8/Y$b;LKa/l;)V", "Lx7/J4;", "b", "Lx7/J4;", "Q", "()Lx7/J4;", "n0", "(Lx7/J4;)V", "binding", "Lz8/b;", "c", "Lz8/b;", "P", "()Lz8/b;", "setActionCreator", "(Lz8/b;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "X", "()Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;)V", "sharedStore", "LQ8/A;", "e", "LQ8/A;", "Z", "()LQ8/A;", "setTimeSelectAdapter", "(LQ8/A;)V", "timeSelectAdapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "Y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;)V", "store", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "h", "Ljava/lang/Runnable;", "timeListScrollRunnable", "i", "isRangeDisplayByOffer", "Lw8/d;", "R", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lkotlin/Function0;", "V", "()LKa/a;", "onNextStepClick", "S", "onBack", "j", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class s extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public J4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p077z8.b actionCreator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public ContentTimeSelectScreenShareStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public A timeSelectAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public ContentTimeSelectScreenStore store;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Runnable timeListScrollRunnable = new Runnable() { // from class: Q8.q
        @Override // java.lang.Runnable
        public final void run() {
            s.o0(this.a);
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isRangeDisplayByOffer;

    /* JADX INFO: compiled from: ContentTimeSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ Ka.l a;

        b(Ka.l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(s sVar, String str, String str2, Y.b bVar, Ka.l lVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAndShowUncancelledDialog");
        }
        if ((i & 4) != 0) {
            bVar = Y.b.PRIMARY;
        }
        if ((i & 8) != 0) {
            lVar = new Ka.l() { // from class: Q8.h
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return s.L((String) obj2);
                }
            };
        }
        sVar.J(str, str2, bVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(String str, String str2, Y.b bVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(str);
        build.c(false);
        build.d(false);
        build.a(str2, bVar);
        return G.a;
    }

    public static /* synthetic */ ActionCreate O(s sVar, Date date, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createContentAvailableTimeAndOfferAction");
        }
        if ((i & 1) != 0) {
            date = null;
        }
        return sVar.N(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:56:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:3: B:14:0x0043->B:58:?, LOOP_END, SYNTHETIC] */
    public static final G b0(s sVar, p079za.q qVar) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        List<ContentTimeRangeEntry> listD;
        Object next;
        C1346t.f(qVar, "<destruct>");
        Date date = (Date) qVar.a();
        ContentTimeSelectInfo contentTimeSelectInfo = (ContentTimeSelectInfo) qVar.b();
        Object obj = null;
        if (date != null) {
            Iterator<T> it = contentTimeSelectInfo.a().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1940p.f(((ContentTimeAvailableEntry) next).getTargetDate(), date, TimeUnit.MINUTES));
            contentTimeAvailableEntry = (ContentTimeAvailableEntry) next;
            if (contentTimeAvailableEntry == null) {
                for (Object obj2 : contentTimeSelectInfo.a()) {
                    if (((ContentTimeAvailableEntry) obj2).getAvailable()) {
                        obj = obj2;
                        break;
                    }
                }
                contentTimeAvailableEntry = (ContentTimeAvailableEntry) obj;
            }
        } else {
            while (r0.hasNext()) {
                if (((ContentTimeAvailableEntry) obj2).getAvailable()) {
                    obj = obj2;
                    break;
                }
            }
            contentTimeAvailableEntry = (ContentTimeAvailableEntry) obj;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) sVar.X().c().e();
        if (bVar == null) {
            return G.a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC0400b.Header(bVar, (O8.c) sVar.X().e().e()));
        List<ContentTimeAvailableEntry> listA = contentTimeSelectInfo.a();
        ArrayList arrayList2 = new ArrayList(C1321q.v(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new AbstractC0400b.TimeRow((ContentTimeAvailableEntry) it2.next()));
        }
        arrayList.addAll(arrayList2);
        sVar.Z().B(arrayList);
        Object[] objArrP = {sVar.P().v()};
        List<ContentTimeRangeEntry> listB = contentTimeSelectInfo.b();
        if (contentTimeAvailableEntry != null) {
            sVar.isRangeDisplayByOffer = true;
            sVar.Z().A(new p079za.q<>(contentTimeAvailableEntry, listB));
        }
        ContentTimeRangeEntry contentTimeRangeEntry = (ContentTimeRangeEntry) sVar.Y().I().e();
        if (contentTimeRangeEntry != null) {
            p079za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = sVar.Z().r();
            if (qVarR == null || (listD = qVarR.d()) == null || listD.isEmpty()) {
                objArrP = C1314j.p(objArrP, sVar.P().f());
            } else {
                Iterator<T> it3 = listD.iterator();
                while (it3.hasNext()) {
                    if (((ContentTimeRangeEntry) it3.next()).a(contentTimeRangeEntry, TimeUnit.MINUTES)) {
                    }
                }
                objArrP = C1314j.p(objArrP, sVar.P().f());
            }
        }
        p066w8.d.c(sVar.R(), (ActionCreate[]) Arrays.copyOf(objArrP, objArrP.length), null, null, 6, null);
        sVar.handler.postDelayed(sVar.timeListScrollRunnable, 100L);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(s sVar, ContentTimeRangeEntry contentTimeRangeEntry) {
        sVar.Z().G(contentTimeRangeEntry);
        sVar.Q().w.setEnabled(contentTimeRangeEntry != null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(s sVar, ContentTimeAvailableEntry availableHour) {
        C1346t.f(availableHour, "availableHour");
        if (C1346t.a(availableHour, (ContentTimeAvailableEntry) sVar.Y().H().e())) {
            return G.a;
        }
        p066w8.d.c(sVar.R(), new ActionCreate[]{sVar.P().u(availableHour)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(s sVar, ContentTimeAvailableEntry it) {
        C1346t.f(it, "it");
        ActionCreate actionCreateN = sVar.N(it.getTargetDate());
        if (actionCreateN != null) {
            sVar.R().b(new ActionCreate[]{actionCreateN}, p066w8.u.FULL_SCREEN, "tag_dispatch_request_content_time_and_offer_for_time_entry");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(s sVar, ContentTimeRangeEntry it) {
        C1346t.f(it, "it");
        p066w8.d.c(sVar.R(), new ActionCreate[]{sVar.P().p(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(s sVar) {
        if (sVar.isRangeDisplayByOffer) {
            sVar.handler.postDelayed(sVar.timeListScrollRunnable, 100L);
        }
        sVar.isRangeDisplayByOffer = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(String str) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(final s sVar, final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        p066w8.d.c(sVar.R(), new ActionCreate[]{sVar.P().v()}, null, null, 6, null);
        if (sVar.a0(actionError)) {
            return G.a;
        }
        Ka.a aVar = new Ka.a() { // from class: Q8.r
            @Override // Ka.a
            public final Object invoke() {
                return s.j0(this.a, actionError);
            }
        };
        String string = sVar.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        Context contextRequireContext = sVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        K.s(contextRequireContext, actionError.getError(), new Ka.a() { // from class: Q8.g
            @Override // Ka.a
            public final Object invoke() {
                return s.m0();
            }
        }, aVar, L.DIALOG, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(s sVar, B8.b bVar) {
        p066w8.d dVarR = sVar.R();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarR, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(s sVar) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        List<AbstractC0400b> listS = sVar.Z().s();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC0400b abstractC0400b = (AbstractC0400b) it.next();
            AbstractC0400b.TimeRow timeRow = abstractC0400b instanceof AbstractC0400b.TimeRow ? (AbstractC0400b.TimeRow) abstractC0400b : null;
            contentTimeAvailableEntry = timeRow != null ? timeRow.getContentTimeAvailableEntry() : null;
            if (contentTimeAvailableEntry != null) {
                arrayList.add(contentTimeAvailableEntry);
            }
        }
        p079za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = sVar.Z().r();
        int iQ0 = C1321q.q0(arrayList, qVarR != null ? qVarR.c() : null);
        int i = iQ0 + 1;
        if (i < 1) {
            iQ0 = i;
        }
        ContentTimeAvailableEntry layoutManager = sVar.Q().y.getLayoutManager();
        contentTimeAvailableEntry = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (contentTimeAvailableEntry != null) {
            contentTimeAvailableEntry.J2(iQ0, 0);
        }
    }

    protected final void J(final String description, final String buttonLabel, final Y.b buttonType, Ka.l<? super String, G> onClickListener) {
        C1346t.f(description, "description");
        C1346t.f(buttonLabel, "buttonLabel");
        C1346t.f(buttonType, "buttonType");
        C1346t.f(onClickListener, "onClickListener");
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Q8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.M(description, buttonLabel, buttonType, (Y.a) obj);
            }
        });
        yB.o(onClickListener);
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    public abstract ActionCreate N(Date targetDate);

    public final p077z8.b P() {
        p077z8.b bVar = this.actionCreator;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final J4 Q() {
        J4 j4 = this.binding;
        if (j4 != null) {
            return j4;
        }
        C1346t.w("binding");
        return null;
    }

    public abstract p066w8.d R();

    public abstract Ka.a<G> S();

    public abstract Ka.a<G> V();

    public final ContentTimeSelectScreenShareStore X() {
        ContentTimeSelectScreenShareStore contentTimeSelectScreenShareStore = this.sharedStore;
        if (contentTimeSelectScreenShareStore != null) {
            return contentTimeSelectScreenShareStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final ContentTimeSelectScreenStore Y() {
        ContentTimeSelectScreenStore contentTimeSelectScreenStore = this.store;
        if (contentTimeSelectScreenStore != null) {
            return contentTimeSelectScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public final A Z() {
        A a = this.timeSelectAdapter;
        if (a != null) {
            return a;
        }
        C1346t.w("timeSelectAdapter");
        return null;
    }

    public abstract boolean a0(B8.b actionError);

    public final void n0(J4 j4) {
        C1346t.f(j4, "<set-?>");
        this.binding = j4;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        n0(J4.D(inflater));
        RecyclerView recyclerView = Q().y;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(Z());
        Drawable drawableF = b0.f.f(recyclerView.getResources(), R.drawable.divider_gray, (Resources.Theme) null);
        if (drawableF != null) {
            androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(recyclerView.getContext(), 1);
            iVar.i(drawableF);
            recyclerView.n(iVar);
        }
        return Q().o();
    }

    public void onDestroyView() {
        this.handler.removeCallbacks(this.timeListScrollRunnable);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar olcToolbar = Q().x;
        C1346t.e(olcToolbar, "olcToolbar");
        olcToolbar.setNavigationOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Y(S()));
        TextView nextStep = Q().w;
        C1346t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new ViewOnClickListenerC1270a0(nextStep, V()));
        LiveData<p079za.q<Date, ContentTimeSelectInfo>> liveDataN = X().n();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN, viewLifecycleOwner, new Ka.l() { // from class: Q8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.b0(this.a, (p079za.q) obj);
            }
        });
        Y().I().i(getViewLifecycleOwner(), new b(new Ka.l() { // from class: Q8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.c0(this.a, (ContentTimeRangeEntry) obj);
            }
        }));
        Z().C(new Ka.l() { // from class: Q8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.d0(this.a, (ContentTimeAvailableEntry) obj);
            }
        });
        LiveData<ContentTimeAvailableEntry> liveDataH = Y().H();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH, viewLifecycleOwner2, new Ka.l() { // from class: Q8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.e0(this.a, (ContentTimeAvailableEntry) obj);
            }
        });
        Z().E(new Ka.l() { // from class: Q8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.f0(this.a, (ContentTimeRangeEntry) obj);
            }
        });
        Z().D(new Ka.a() { // from class: Q8.n
            @Override // Ka.a
            public final Object invoke() {
                return s.g0(this.a);
            }
        });
        LiveData<String> liveDataD = X().d();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataD, viewLifecycleOwner3, new Ka.l() { // from class: Q8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.h0((String) obj);
            }
        });
        LiveData<B8.b> liveDataA = X().a();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner4, new Ka.l() { // from class: Q8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.i0(this.a, (B8.b) obj);
            }
        });
    }
}
