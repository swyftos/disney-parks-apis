package P8;

import K8.Z;
import X8.ShowDialogEvent;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4365c0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p256t7.H4;
import p283v8.ActionCreate;
import p311xa.A0;
import p311xa.C5737p;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: ContentTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J?\u0010#\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180!H\u0004¢\u0006\u0004\b#\u0010$R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010\fR\u001c\u0010\\\u001a\u00020W8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00180]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00180]8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006e"}, d2 = {"LP8/s;", "La7/b;", "<init>", "()V", "Ljava/util/Date;", "targetDate", "Lv8/b;", "L", "(Ljava/util/Date;)Lv8/b;", "LA8/b;", "actionError", "", "Z", "(LA8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "description", "buttonLabel", "LK8/Z$b;", "buttonType", "Lkotlin/Function1;", "onClickListener", "H", "(Ljava/lang/String;Ljava/lang/String;LK8/Z$b;LKa/l;)V", "Lt7/H4;", "b", "Lt7/H4;", "O", "()Lt7/H4;", "n0", "(Lt7/H4;)V", "binding", "Ly8/b;", "c", "Ly8/b;", "N", "()Ly8/b;", "setActionCreator", "(Ly8/b;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "V", "()Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;)V", "sharedStore", "LP8/A;", "e", "LP8/A;", "Y", "()LP8/A;", "setTimeSelectAdapter", "(LP8/A;)V", "timeSelectAdapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "W", "()Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;)V", "store", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "h", "Ljava/lang/Runnable;", "timeListScrollRunnable", "i", "isRangeDisplayByOffer", "Lv8/d;", "Q", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lkotlin/Function0;", "T", "()LKa/a;", "onNextStepClick", "R", "onBack", "j", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class s extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public H4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p322y8.b actionCreator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ContentTimeSelectScreenShareStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public A timeSelectAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ContentTimeSelectScreenStore store;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Runnable timeListScrollRunnable = new Runnable() { // from class: P8.q
        @Override // java.lang.Runnable
        public final void run() {
            s.o0(this.f9921a);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isRangeDisplayByOffer;

    /* JADX INFO: compiled from: ContentTimeSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements androidx.p013lifecycle.u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f9933a;

        b(Ka.l function) {
            C4448t.f(function, "function");
            this.f9933a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f9933a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f9933a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.p013lifecycle.u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void I(s sVar, String str, String str2, Z.b bVar, Ka.l lVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAndShowUncancelledDialog");
        }
        if ((i10 & 4) != 0) {
            bVar = Z.b.PRIMARY;
        }
        if ((i10 & 8) != 0) {
            lVar = new Ka.l() { // from class: P8.h
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return s.J((String) obj2);
                }
            };
        }
        sVar.H(str, str2, bVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(String str, String str2, Z.b bVar, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(str);
        build.c(false);
        build.d(false);
        build.a(str2, bVar);
        return G.f62060a;
    }

    public static /* synthetic */ ActionCreate M(s sVar, Date date, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createContentAvailableTimeAndOfferAction");
        }
        if ((i10 & 1) != 0) {
            date = null;
        }
        return sVar.L(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:56:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:3: B:14:0x0043->B:58:?, LOOP_END, SYNTHETIC] */
    public static final G b0(s sVar, p337za.q qVar) {
        ContentTimeAvailableEntry contentTimeAvailableEntry;
        List<ContentTimeRangeEntry> listD;
        Object next;
        C4448t.f(qVar, "<destruct>");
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
            } while (!C5737p.f(((ContentTimeAvailableEntry) next).getTargetDate(), date, TimeUnit.MINUTES));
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
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = sVar.V().c().e();
        if (bVarE == null) {
            return G.f62060a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC1680b.Header(bVarE, sVar.V().e().e()));
        List<ContentTimeAvailableEntry> listA = contentTimeSelectInfo.a();
        ArrayList arrayList2 = new ArrayList(C4423q.v(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new AbstractC1680b.TimeRow((ContentTimeAvailableEntry) it2.next()));
        }
        arrayList.addAll(arrayList2);
        sVar.Y().B(arrayList);
        Object[] objArrP = {sVar.N().s()};
        List<ContentTimeRangeEntry> listB = contentTimeSelectInfo.b();
        if (contentTimeAvailableEntry != null) {
            sVar.isRangeDisplayByOffer = true;
            sVar.Y().A(new p337za.q<>(contentTimeAvailableEntry, listB));
        }
        ContentTimeRangeEntry contentTimeRangeEntryE = sVar.W().I().e();
        if (contentTimeRangeEntryE != null) {
            p337za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = sVar.Y().r();
            if (qVarR == null || (listD = qVarR.d()) == null || listD.isEmpty()) {
                objArrP = C4416j.p(objArrP, sVar.N().e());
            } else {
                Iterator<T> it3 = listD.iterator();
                while (it3.hasNext()) {
                    if (((ContentTimeRangeEntry) it3.next()).a(contentTimeRangeEntryE, TimeUnit.MINUTES)) {
                    }
                }
                objArrP = C4416j.p(objArrP, sVar.N().e());
            }
        }
        p283v8.d.c(sVar.Q(), (ActionCreate[]) Arrays.copyOf(objArrP, objArrP.length), null, null, 6, null);
        sVar.handler.postDelayed(sVar.timeListScrollRunnable, 100L);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(s sVar, ContentTimeRangeEntry contentTimeRangeEntry) {
        sVar.Y().G(contentTimeRangeEntry);
        sVar.O().f52159w.setEnabled(contentTimeRangeEntry != null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(s sVar, ContentTimeAvailableEntry availableHour) {
        C4448t.f(availableHour, "availableHour");
        if (C4448t.a(availableHour, sVar.W().H().e())) {
            return G.f62060a;
        }
        p283v8.d.c(sVar.Q(), new ActionCreate[]{sVar.N().m(availableHour)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(s sVar, ContentTimeAvailableEntry it) {
        C4448t.f(it, "it");
        ActionCreate actionCreateL = sVar.L(it.getTargetDate());
        if (actionCreateL != null) {
            sVar.Q().b(new ActionCreate[]{actionCreateL}, p283v8.v.FULL_SCREEN, "tag_dispatch_request_content_time_and_offer_for_time_entry");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(s sVar, ContentTimeRangeEntry it) {
        C4448t.f(it, "it");
        p283v8.d.c(sVar.Q(), new ActionCreate[]{sVar.N().w(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(s sVar) {
        if (sVar.isRangeDisplayByOffer) {
            sVar.handler.postDelayed(sVar.timeListScrollRunnable, 100L);
        }
        sVar.isRangeDisplayByOffer = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(String str) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(final s sVar, final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        p283v8.d.c(sVar.Q(), new ActionCreate[]{sVar.N().s()}, null, null, 6, null);
        if (sVar.Z(actionError)) {
            return G.f62060a;
        }
        Ka.a aVar = new Ka.a() { // from class: P8.r
            @Override // Ka.a
            public final Object invoke() {
                return s.l0(this.f9922a, actionError);
            }
        };
        String string = sVar.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        Context contextRequireContext = sVar.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        M.s(contextRequireContext, actionError.getError(), new Ka.a() { // from class: P8.g
            @Override // Ka.a
            public final Object invoke() {
                return s.m0();
            }
        }, aVar, N.DIALOG, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(s sVar, A8.b bVar) {
        p283v8.d dVarQ = sVar.Q();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarQ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(s sVar) {
        List<AbstractC1680b> listS = sVar.Y().s();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC1680b abstractC1680b = (AbstractC1680b) it.next();
            AbstractC1680b.TimeRow timeRow = abstractC1680b instanceof AbstractC1680b.TimeRow ? (AbstractC1680b.TimeRow) abstractC1680b : null;
            ContentTimeAvailableEntry contentTimeAvailableEntry = timeRow != null ? timeRow.getContentTimeAvailableEntry() : null;
            if (contentTimeAvailableEntry != null) {
                arrayList.add(contentTimeAvailableEntry);
            }
        }
        p337za.q<ContentTimeAvailableEntry, List<ContentTimeRangeEntry>> qVarR = sVar.Y().r();
        int iQ0 = C4423q.q0(arrayList, qVarR != null ? qVarR.c() : null);
        int i10 = iQ0 + 1;
        if (i10 < 1) {
            iQ0 = i10;
        }
        RecyclerView.p layoutManager = sVar.O().f52161y.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.J2(iQ0, 0);
        }
    }

    protected final void H(final String description, final String buttonLabel, final Z.b buttonType, Ka.l<? super String, G> onClickListener) {
        C4448t.f(description, "description");
        C4448t.f(buttonLabel, "buttonLabel");
        C4448t.f(buttonType, "buttonType");
        C4448t.f(onClickListener, "onClickListener");
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: P8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.K(description, buttonLabel, buttonType, (Z.a) obj);
            }
        });
        zB.p(onClickListener);
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }

    public abstract ActionCreate L(Date targetDate);

    public final p322y8.b N() {
        p322y8.b bVar = this.actionCreator;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final H4 O() {
        H4 h10 = this.binding;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("binding");
        return null;
    }

    public abstract p283v8.d Q();

    public abstract Ka.a<G> R();

    public abstract Ka.a<G> T();

    public final ContentTimeSelectScreenShareStore V() {
        ContentTimeSelectScreenShareStore contentTimeSelectScreenShareStore = this.sharedStore;
        if (contentTimeSelectScreenShareStore != null) {
            return contentTimeSelectScreenShareStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final ContentTimeSelectScreenStore W() {
        ContentTimeSelectScreenStore contentTimeSelectScreenStore = this.store;
        if (contentTimeSelectScreenStore != null) {
            return contentTimeSelectScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public final A Y() {
        A a10 = this.timeSelectAdapter;
        if (a10 != null) {
            return a10;
        }
        C4448t.w("timeSelectAdapter");
        return null;
    }

    public abstract boolean Z(A8.b actionError);

    public final void n0(H4 h10) {
        C4448t.f(h10, "<set-?>");
        this.binding = h10;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        n0(H4.D(inflater));
        RecyclerView recyclerView = O().f52161y;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(Y());
        Drawable drawableF = p001a0.f.f(recyclerView.getResources(), R$drawable.divider_gray, null);
        if (drawableF != null) {
            androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(recyclerView.getContext(), 1);
            iVar.i(drawableF);
            recyclerView.o(iVar);
        }
        return O().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.handler.removeCallbacks(this.timeListScrollRunnable);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar olcToolbar = O().f52160x;
        C4448t.e(olcToolbar, "olcToolbar");
        olcToolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(R()));
        TextView nextStep = O().f52159w;
        C4448t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new ViewOnClickListenerC4365c0(nextStep, T()));
        LiveData<p337za.q<Date, ContentTimeSelectInfo>> liveDataN = V().n();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataN, viewLifecycleOwner, new Ka.l() { // from class: P8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.b0(this.f9911a, (p337za.q) obj);
            }
        });
        W().I().i(getViewLifecycleOwner(), new b(new Ka.l() { // from class: P8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.c0(this.f9915a, (ContentTimeRangeEntry) obj);
            }
        }));
        Y().C(new Ka.l() { // from class: P8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.d0(this.f9916a, (ContentTimeAvailableEntry) obj);
            }
        });
        LiveData<ContentTimeAvailableEntry> liveDataH = W().H();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataH, viewLifecycleOwner2, new Ka.l() { // from class: P8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.e0(this.f9917a, (ContentTimeAvailableEntry) obj);
            }
        });
        Y().E(new Ka.l() { // from class: P8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.f0(this.f9918a, (ContentTimeRangeEntry) obj);
            }
        });
        Y().D(new Ka.a() { // from class: P8.n
            @Override // Ka.a
            public final Object invoke() {
                return s.g0(this.f9919a);
            }
        });
        LiveData<String> liveDataD = V().d();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataD, viewLifecycleOwner3, new Ka.l() { // from class: P8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.h0((String) obj);
            }
        });
        LiveData<A8.b> liveDataA = V().a();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner4, new Ka.l() { // from class: P8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.i0(this.f9920a, (A8.b) obj);
            }
        });
    }
}
