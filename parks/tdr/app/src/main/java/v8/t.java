package V8;

import D8.LocationState;
import D8.User;
import L8.F;
import O7.y0;
import U7.C1952v;
import U7.C1960z0;
import U7.P0;
import U7.d1;
import U7.q1;
import U7.r1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.W;
import p079za.G;
import x7.F6;

/* JADX INFO: compiled from: FacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020'2\u0006\u0010*\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010\u0007J7\u00107\u001a\u00020'2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000202H\u0004¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b;\u0010:Ji\u0010>\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0004¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u00020'*\u0002022\u0006\u0010<\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00142\b\b\u0002\u0010A\u001a\u00020\u0014H\u0004¢\u0006\u0004\bB\u0010CJ#\u0010F\u001a\u00020'*\u00020D2\u0006\u0010E\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\bF\u0010GJ\u001b\u0010I\u001a\u00020'*\u00020D2\u0006\u0010H\u001a\u00020\u0014H\u0004¢\u0006\u0004\bI\u0010JJ+\u0010N\u001a\u00020'*\u00020D2\u0006\u0010K\u001a\u00020\u00142\u0006\u0010M\u001a\u00020L2\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\bN\u0010OJ\u001b\u0010Q\u001a\u00020'*\u00020D2\u0006\u0010P\u001a\u00020\u0014H\u0004¢\u0006\u0004\bQ\u0010JJ/\u0010V\u001a\u00020'*\u00020D2\u0006\u0010R\u001a\u00020\u00142\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010U\u001a\u0004\u0018\u00010\u0012H\u0004¢\u0006\u0004\bV\u0010WJ+\u0010Z\u001a\u00020'2\u0006\u0010M\u001a\u00020L2\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010/\u001a\u0004\u0018\u00010.H\u0004¢\u0006\u0004\bZ\u0010[J\u001f\u0010]\u001a\u00020'2\u0006\u0010/\u001a\u00020.2\u0006\u0010\\\u001a\u000202H\u0004¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020'2\u0006\u0010/\u001a\u00020.2\u0006\u0010\\\u001a\u000202H\u0004¢\u0006\u0004\b_\u0010^J\u001b\u0010`\u001a\u00020'*\u0002042\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b`\u0010aJ%\u0010d\u001a\u00020'2\u0014\u0010c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010X\u0012\u0004\u0012\u00020'0bH\u0004¢\u0006\u0004\bd\u0010eJ%\u0010g\u001a\u00020'2\u0014\u0010c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010f\u0012\u0004\u0012\u00020'0bH\u0004¢\u0006\u0004\bg\u0010eJ%\u0010i\u001a\u00020'2\u0014\u0010c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010h\u0012\u0004\u0012\u00020'0bH\u0004¢\u0006\u0004\bi\u0010eR\"\u0010q\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u0090\u0001\u001a\u00020\u00148DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0084\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0097\u0001"}, d2 = {"LV8/t;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;", "activity", "LD8/u;", "V", "(Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;)LD8/u;", "LZ7/g;", "X", "(Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;)LZ7/g;", "Ljava/util/Date;", "startAt", "", "displayEndAt", "", "isSunset", "isValidOperating", "displayOperatingStatus", "", "operatingMessageColor", "showLineCutStatusMessage", "Landroid/view/View;", "L", "(Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;ILjava/lang/String;)Landroid/view/View;", "Landroid/view/ViewGroup;", "viewGroup", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "allNightDayOperationTimeLayoutDate", "operatingStatus", "K", "(Landroid/view/ViewGroup;Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;Ljava/lang/String;ILjava/lang/String;)Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "LP7/a;", "facility", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "facilityDetailTopView", "Landroid/widget/LinearLayout;", "overviewLayout", "Landroid/widget/TextView;", "overviewText", "announcementLayout", "H", "(LP7/a;Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "a0", "(LP7/a;)Z", "P", "isAllNightDay", "endAt", "M", "(ZLandroid/view/ViewGroup;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;ILjava/lang/String;)Landroid/view/View;", "hasOperatingStatus", "hasShowLineCutStatus", "n0", "(Landroid/widget/LinearLayout;ZZZ)V", "Landroid/widget/Button;", "canShowOnDetailMap", "q0", "(Landroid/widget/Button;ZLP7/a;)V", "isEntryRequest", "p0", "(Landroid/widget/Button;Z)V", "isPremierAccess", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "s0", "(Landroid/widget/Button;ZLjp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)V", "isPriorityPass", "u0", "isReservation", "LO7/y0;", "siteIdType", "facilityCodeForReservation", "v0", "(Landroid/widget/Button;ZLO7/y0;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "standbyPassCategory", "m0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;LP7/a;)V", "explanationItemLayout", "F", "(LP7/a;Landroid/widget/LinearLayout;)V", "D", "r0", "(Landroid/widget/TextView;LP7/a;)V", "Lkotlin/Function1;", "function", "h0", "(LKa/l;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "f0", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "d0", "Lw8/d;", "b", "Lw8/d;", "R", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "Z", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;)V", "sharedStore", "Lx8/W;", "d", "Lx8/W;", "Y", "()Lx8/W;", "setSharedActionCreator", "(Lx8/W;)V", "sharedActionCreator", "Lv7/b;", "e", "Lza/k;", "Q", "()Lv7/b;", "args", "", "f", "S", "()J", "facilityId", "g", "b0", "()Z", "isSnapPhoto", "h", "LD8/u;", "locationState", "i", "LZ7/g;", "loginSession", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class t extends e7.b implements InterfaceC1291m, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, jp.tokyodisneyresort.portalapp.ui.entryrequest.d, jp.tokyodisneyresort.portalapp.ui.prioritypass.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public FacilityDetailCommonScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public W sharedActionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p079za.k args = p079za.l.a(new Ka.a() { // from class: V8.m
        @Override // Ka.a
        public final Object invoke() {
            return t.G(this.a);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final p079za.k facilityId = p079za.l.a(new Ka.a() { // from class: V8.n
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(t.O(this.a));
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final p079za.k isSnapPhoto = p079za.l.a(new Ka.a() { // from class: V8.o
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(t.c0(this.a));
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private LocationState locationState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Z7.g loginSession;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Accessibility) t).N9()), Long.valueOf(((Accessibility) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Announcement) t).N9()), Long.valueOf(((Announcement) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ t b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public c(View view, t tVar) {
            this.a = view;
            this.b = tVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            t tVar = this.b;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Z7.g gVar = this.b.loginSession;
            boolean zF = gVar != null ? gVar.f() : false;
            LocationState locationState = this.b.locationState;
            tVar.J(contextRequireContext, zF, locationState != null ? locationState.getIsInPark() : false, 1003, R.string.label_error_entry_request_within_park, this.b.new d());
        }
    }

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements Ka.a<G> {
        d() {
        }

        public final void a() {
            p066w8.d.c(t.this.R(), new ActionCreate[]{t.this.Y().e()}, null, null, 6, null);
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ t b;
        final /* synthetic */ P7.a c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public e(View view, t tVar, P7.a aVar) {
            this.a = view;
            this.b = tVar;
            this.c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            t tVar = this.b;
            DetailMapActivity.Companion companion = DetailMapActivity.INSTANCE;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            tVar.startActivity(companion.a(contextRequireContext, this.c.getId(), C1952v.e(this.c), (240 & 8) != 0 ? false : this.b.b0(), (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? ta.n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ t b;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b c;
        final /* synthetic */ P7.a d;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, t tVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
            this.a = view;
            this.b = tVar;
            this.c = bVar;
            this.d = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            t tVar = this.b;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Z7.g gVar = this.b.loginSession;
            boolean zF = gVar != null ? gVar.f() : false;
            LocationState locationState = this.b.locationState;
            tVar.J(contextRequireContext, zF, locationState != null ? locationState.getIsInPark() : false, 1005, R.string.label_error_premier_access_within_park, this.b.new g(this.c, this.d));
        }
    }

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class g implements Ka.a<G> {
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b b;
        final /* synthetic */ P7.a c;

        g(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
            this.b = bVar;
            this.c = aVar;
        }

        public final void a() {
            t tVar = t.this;
            PremierAccessActivity.Companion companion = PremierAccessActivity.INSTANCE;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            tVar.startActivityForResult(companion.a(contextRequireContext, this.b, this.c), 1006);
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ t b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public h(View view, t tVar) {
            this.a = view;
            this.b = tVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            t tVar = this.b;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Z7.g gVar = this.b.loginSession;
            boolean zF = gVar != null ? gVar.f() : false;
            LocationState locationState = this.b.locationState;
            tVar.J(contextRequireContext, zF, locationState != null ? locationState.getIsInPark() : false, 1007, R.string.label_error_priority_pass_within_park, this.b.new i());
        }
    }

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class i implements Ka.a<G> {
        i() {
        }

        public final void a() {
            p066w8.d.c(t.this.R(), new ActionCreate[]{t.this.Y().f()}, null, null, 6, null);
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ t b;
        final /* synthetic */ y0 c;
        final /* synthetic */ String d;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ j b;

            public a(View view, j jVar) {
                this.a = view;
                this.b = jVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public j(View view, t tVar, y0 y0Var, String str) {
            this.a = view;
            this.b = tVar;
            this.c = y0Var;
            this.d = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            t tVar = this.b;
            Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
            Context contextRequireContext = tVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            tVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(companion, contextRequireContext, this.c, null, this.d, 4, null), 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v7.b G(t tVar) {
        v7.b.a aVar = v7.b.c;
        Bundle arguments = tVar.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return aVar.a(arguments);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View K(ViewGroup viewGroup, AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate, String operatingStatus, int operatingMessageColor, String showLineCutStatusMessage) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_all_night_day_operation, viewGroup, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView");
        AllNightDayOperationTimeLayoutView allNightDayOperationTimeLayoutView = (AllNightDayOperationTimeLayoutView) viewInflate;
        allNightDayOperationTimeLayoutView.setOperationData(allNightDayOperationTimeLayoutDate);
        TextView textView = allNightDayOperationTimeLayoutView.getBinding().C;
        C1346t.c(textView);
        d1.j(textView, showLineCutStatusMessage);
        d1.d(textView, R.color.b4);
        TextView textView2 = allNightDayOperationTimeLayoutView.getBinding().A;
        C1346t.c(textView2);
        d1.j(textView2, operatingStatus);
        d1.d(textView2, operatingMessageColor);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View L(Date startAt, String displayEndAt, boolean isSunset, boolean isValidOperating, String displayOperatingStatus, int operatingMessageColor, String showLineCutStatusMessage) {
        F6 f6D = F6.D(getLayoutInflater());
        OperationTimeLayoutView operationTimeLayoutView = f6D.x;
        String string = getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        operationTimeLayoutView.d(M.a(startAt, string), displayEndAt, isSunset, isValidOperating ? R.color.b4 : R.color.g3);
        TextView textView = f6D.y;
        C1346t.c(textView);
        d1.j(textView, showLineCutStatusMessage);
        d1.d(textView, R.color.b4);
        TextView textView2 = f6D.w;
        C1346t.c(textView2);
        d1.j(textView2, displayOperatingStatus);
        d1.d(textView2, operatingMessageColor);
        View viewO = f6D.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public static /* synthetic */ View N(t tVar, boolean z, ViewGroup viewGroup, Date date, Date date2, String str, boolean z2, boolean z3, String str2, int i2, String str3, int i3, Object obj) {
        if (obj == null) {
            return tVar.M(z, viewGroup, date, date2, str, z2, z3, str2, (i3 & 256) != 0 ? R.color.b4 : i2, (i3 & 512) != 0 ? null : str3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTimeOpenView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long O(t tVar) {
        return tVar.Q().a();
    }

    private final LocationState V(FacilityDetailActivity activity) {
        return (LocationState) activity.Y2().getStore().b();
    }

    private final Z7.g X(FacilityDetailActivity activity) {
        return ((User) activity.g3().getUserStore().b()).getLoginSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c0(t tVar) {
        return tVar.Q().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(Ka.l lVar, EntryRequestMasterV2 entryRequestMasterV2) {
        lVar.invoke(entryRequestMasterV2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(Ka.l lVar, PriorityPassMasterByCategory priorityPassMasterByCategory) {
        lVar.invoke(priorityPassMasterByCategory);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(Ka.l lVar, StandbyPassCategory standbyPassCategory) {
        lVar.invoke(standbyPassCategory);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(t tVar, B8.b it) {
        C1346t.f(it, "it");
        if (it.getError() instanceof DataNotFoundException) {
            tVar.requireActivity().finish();
        }
        return G.a;
    }

    public static /* synthetic */ void o0(t tVar, LinearLayout linearLayout, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDivider");
        }
        if ((i2 & 4) != 0) {
            z3 = false;
        }
        tVar.n0(linearLayout, z, z2, z3);
    }

    protected final void D(P7.a facility, LinearLayout explanationItemLayout) {
        List listT0;
        C1346t.f(facility, "facility");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        Collection collectionQa = facility.Qa();
        if (collectionQa.isEmpty()) {
            collectionQa = null;
        }
        if (collectionQa == null || (listT0 = C1321q.T0(collectionQa, new a())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Accessibility) it.next()).getName());
        }
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        explanationItemLayout.addView(new F(contextRequireContext, R.string.label_details_accessibilities, arrayList));
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void E(Context context, int i2, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i2, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    protected final void F(P7.a facility, LinearLayout explanationItemLayout) {
        C1346t.f(facility, "facility");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        List<String> listD = C1952v.d(facility);
        if (listD.isEmpty()) {
            listD = null;
        }
        if (listD != null) {
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            explanationItemLayout.addView(new F(contextRequireContext, R.string.label_details_good_to_know, listD));
        }
    }

    protected final void H(P7.a facility, FacilityDetailTopView facilityDetailTopView, LinearLayout overviewLayout, TextView overviewText, LinearLayout announcementLayout) {
        List<Announcement> listT0;
        C1346t.f(facility, "facility");
        C1346t.f(facilityDetailTopView, "facilityDetailTopView");
        C1346t.f(overviewLayout, "overviewLayout");
        C1346t.f(overviewText, "overviewText");
        C1346t.f(announcementLayout, "announcementLayout");
        facilityDetailTopView.setFacility(facility);
        d1.b(overviewText, facility.Kb());
        io.realm.W wEg = facility.Eg();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wEg) {
            String strZm = ((Announcement) obj).Zm();
            if (strZm != null && strZm.length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null || (listT0 = C1321q.T0(arrayList, new b())) == null) {
            announcementLayout.setVisibility(8);
        } else {
            for (Announcement announcement : listT0) {
                TextView textView = new TextView(requireContext());
                d1.c(textView, R.style.C4B4);
                textView.setText(announcement.Zm());
                announcementLayout.addView(textView, new ViewGroup.LayoutParams(-1, -2));
                overviewLayout.findViewById(R.id.text_overview);
            }
        }
        r1.b(overviewLayout);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i2, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i2, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    public void J(Object obj, boolean z, boolean z2, int i2, int i3, Ka.a<G> aVar) {
        InterfaceC1291m.b.a(this, obj, z, z2, i2, i3, aVar);
    }

    protected final View M(boolean isAllNightDay, ViewGroup viewGroup, Date startAt, Date endAt, String displayEndAt, boolean isSunset, boolean isValidOperating, String displayOperatingStatus, int operatingMessageColor, String showLineCutStatusMessage) {
        C1346t.f(viewGroup, "viewGroup");
        C1346t.f(startAt, "startAt");
        C1346t.f(displayEndAt, "displayEndAt");
        if (isAllNightDay) {
            return K(viewGroup, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(startAt, endAt, isSunset, isValidOperating ? R.color.b4 : R.color.g3), displayOperatingStatus, operatingMessageColor, showLineCutStatusMessage);
        }
        return L(startAt, displayEndAt, isSunset, isValidOperating, displayOperatingStatus, operatingMessageColor, showLineCutStatusMessage);
    }

    protected final boolean P(P7.a facility) {
        g8.a openState;
        C1346t.f(facility, "facility");
        LocationState locationState = this.locationState;
        if (locationState == null || (openState = locationState.getOpenState()) == null) {
            return false;
        }
        return openState.a(facility.K6());
    }

    protected final v7.b Q() {
        return (v7.b) this.args.getValue();
    }

    public final p066w8.d R() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    protected final long S() {
        return ((Number) this.facilityId.getValue()).longValue();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i2, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i2, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    public final W Y() {
        W w = this.sharedActionCreator;
        if (w != null) {
            return w;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final FacilityDetailCommonScreenStore Z() {
        FacilityDetailCommonScreenStore facilityDetailCommonScreenStore = this.sharedStore;
        if (facilityDetailCommonScreenStore != null) {
            return facilityDetailCommonScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    protected final boolean a0(P7.a facility) {
        C1346t.f(facility, "facility");
        LocationState locationState = this.locationState;
        if (locationState != null) {
            return C1952v.m(facility, locationState.getOpenState());
        }
        return false;
    }

    protected final boolean b0() {
        return ((Boolean) this.isSnapPhoto.getValue()).booleanValue();
    }

    protected final void d0(final Ka.l<? super EntryRequestMasterV2, G> function) {
        C1346t.f(function, "function");
        LiveData<EntryRequestMasterV2> liveDataQ = Z().Q();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ, viewLifecycleOwner, new Ka.l() { // from class: V8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.e0(function, (EntryRequestMasterV2) obj);
            }
        });
    }

    protected final void f0(final Ka.l<? super PriorityPassMasterByCategory, G> function) {
        C1346t.f(function, "function");
        LiveData<PriorityPassMasterByCategory> liveDataR = Z().R();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR, viewLifecycleOwner, new Ka.l() { // from class: V8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.g0(function, (PriorityPassMasterByCategory) obj);
            }
        });
    }

    protected final void h0(final Ka.l<? super StandbyPassCategory, G> function) {
        C1346t.f(function, "function");
        LiveData<StandbyPassCategory> liveDataS = Z().S();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataS, viewLifecycleOwner, new Ka.l() { // from class: V8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.i0(function, (StandbyPassCategory) obj);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void k0(Context context, int i2, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i2, priorityPassMasterByCategory, bVar, aVar);
    }

    protected final void m0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, StandbyPassCategory standbyPassCategory, P7.a facility) {
        C1346t.f(categoryType, "categoryType");
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        z(contextRequireContext, 1002, standbyPassCategory, categoryType, facility);
    }

    protected final void n0(LinearLayout linearLayout, boolean z, boolean z2, boolean z3) {
        C1346t.f(linearLayout, "<this>");
        int i2 = (z || z2 || z3) ? R.drawable.divider_16dp : R.drawable.divider_8dp;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        linearLayout.setDividerDrawable(P0.b(i2, contextRequireContext));
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        androidx.fragment.app.u uVarRequireActivity = requireActivity();
        FacilityDetailActivity facilityDetailActivity = uVarRequireActivity instanceof FacilityDetailActivity ? (FacilityDetailActivity) uVarRequireActivity : null;
        if (facilityDetailActivity != null) {
            this.locationState = V(facilityDetailActivity);
            this.loginSession = X(facilityDetailActivity);
        }
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        androidx.fragment.app.u uVarRequireActivity = requireActivity();
        FacilityDetailActivity facilityDetailActivity = uVarRequireActivity instanceof FacilityDetailActivity ? (FacilityDetailActivity) uVarRequireActivity : null;
        if (facilityDetailActivity != null) {
            this.locationState = V(facilityDetailActivity);
            this.loginSession = X(facilityDetailActivity);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        LiveData<B8.b> liveDataA = Z().a();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner, new Ka.l() { // from class: V8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.j0(this.a, (B8.b) obj);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void p(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i2, entryRequestMasterV2, z, fragmentManager, aVar);
    }

    protected final void p0(Button button, boolean z) {
        C1346t.f(button, "<this>");
        button.setVisibility(z ? 0 : 8);
        if (button.getVisibility() == 0) {
            button.setOnClickListener(new c(button, this));
        }
    }

    protected final void q0(Button button, boolean z, P7.a facility) {
        C1346t.f(button, "<this>");
        C1346t.f(facility, "facility");
        button.setVisibility(z ? 0 : 8);
        if (button.getVisibility() == 0) {
            button.setOnClickListener(new e(button, this, facility));
        }
    }

    protected final void r0(TextView textView, P7.a facility) {
        C1346t.f(textView, "<this>");
        C1346t.f(facility, "facility");
        d1.b(textView, facility.na());
    }

    protected final void s0(Button button, boolean z, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility) {
        C1346t.f(button, "<this>");
        C1346t.f(categoryType, "categoryType");
        C1346t.f(facility, "facility");
        button.setVisibility(z ? 0 : 8);
        if (button.getVisibility() == 0) {
            button.setOnClickListener(new f(button, this, categoryType, facility));
        }
    }

    protected final void u0(Button button, boolean z) {
        C1346t.f(button, "<this>");
        button.setVisibility(z ? 0 : 8);
        button.setOnClickListener(new h(button, this));
    }

    protected final void v0(Button button, boolean z, y0 y0Var, String str) {
        C1346t.f(button, "<this>");
        button.setVisibility(z ? 0 : 8);
        if (button.getVisibility() != 0 || y0Var == null) {
            return;
        }
        button.setOnClickListener(new j(button, this, y0Var, str));
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i2, entryRequestMasterV2, z, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i2, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i2, standbyPassCategory, bVar, aVar);
    }
}
