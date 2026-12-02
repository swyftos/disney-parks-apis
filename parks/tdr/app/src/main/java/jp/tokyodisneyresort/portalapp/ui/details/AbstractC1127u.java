package jp.tokyodisneyresort.portalapp.ui.details;

import D8.DetailScreen;
import D8.LocationState;
import D8.User;
import U7.C1952v;
import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.W0;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b%\u0010&J/\u0010-\u001a\u00020\f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J+\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u00102\u001a\u00020\u0006H\u0004¢\u0006\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00108\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00108\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00108\u001a\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR(\u0010[\u001a\b\u0012\u0004\u0012\u00020\f0T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR.\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR.\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010^\u001a\u0004\be\u0010`\"\u0004\bf\u0010bR.\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010^\u001a\u0004\bi\u0010`\"\u0004\bj\u0010bR.\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR.\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010^\u001a\u0004\bq\u0010`\"\u0004\br\u0010bR.\u0010x\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010^\u001a\u0004\bv\u0010`\"\u0004\bw\u0010bR.\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010^\u001a\u0004\bz\u0010`\"\u0004\b{\u0010bR&\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0005\b\u0081\u0001\u0010\u000eR,\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R(\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R+\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\f0T8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\"\u0010V\u001a\u0005\b\u0090\u0001\u0010X\"\u0005\b\u0091\u0001\u0010ZR)\u0010\u0099\u0001\u001a\u00030\u0093\u00018\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0005\b \u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010¡\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R)\u0010¨\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b-\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R7\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030ª\u00010©\u00018\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\b\r\u0010«\u0001\u0012\u0005\b°\u0001\u0010\u0011\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R)\u0010¸\u0001\u001a\u00030²\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b4\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010À\u0001\u001a\u00030¹\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R*\u0010È\u0001\u001a\u00030Á\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001¨\u0006É\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/a;", "facility", "Lza/G;", "v", "(LP7/a;)V", "setAnnouncements", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "id", "", "facilityCode", "LT7/h;", "type", "Q", "(JLjava/lang/String;LT7/h;)V", "setBackButtonIcon", "(Ljava/lang/Integer;)V", "getPremierAccessMaster", "Landroid/widget/LinearLayout;", "explanationItemLayout", "s", "(LP7/a;Landroid/widget/LinearLayout;)V", "r", "Landroid/widget/TextView;", "notesView", "O", "(LP7/a;Landroid/widget/TextView;)V", "facilityInfo", "", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "u", "(LP7/a;ZZLg8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "allNightDayOperationTimeLayoutDate", "operatingStatus", "operatingMessageColor", "Landroid/view/View;", "w", "(Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;Ljava/lang/String;I)Landroid/view/View;", "Landroid/widget/ScrollView;", "a", "Lza/k;", "getContainer", "()Landroid/widget/ScrollView;", "container", "Landroid/widget/ImageButton;", "b", "getBackButton", "()Landroid/widget/ImageButton;", "backButton", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "c", "getFacilityDetailTopView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "facilityDetailTopView", "d", "getOverViewTextView", "()Landroid/widget/TextView;", "overViewTextView", "e", "getAnnouncementLayout", "()Landroid/widget/LinearLayout;", "announcementLayout", "Landroid/view/LayoutInflater;", "f", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "layoutInflater", "Lkotlin/Function0;", "g", "LKa/a;", "getBackClickListener", "()LKa/a;", "setBackClickListener", "(LKa/a;)V", "backClickListener", "Lkotlin/Function1;", "h", "LKa/l;", "getErrorDataCallBack", "()LKa/l;", "setErrorDataCallBack", "(LKa/l;)V", "errorDataCallBack", "i", "getStandbyPassClickListener", "setStandbyPassClickListener", "standbyPassClickListener", "j", "getEntryRequestClickListener", "setEntryRequestClickListener", "entryRequestClickListener", "k", "getPremierAccessClickListener", "setPremierAccessClickListener", "premierAccessClickListener", "l", "getMobileOrderClickListener", "setMobileOrderClickListener", "mobileOrderClickListener", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "m", "getPremierAccessMasterCompletionListener", "setPremierAccessMasterCompletionListener", "premierAccessMasterCompletionListener", "n", "getPriorityPassClickListener", "setPriorityPassClickListener", "priorityPassClickListener", "o", "LP7/a;", "getFacility", "()LP7/a;", "setFacility", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "p", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "q", "Z", "A", "()Z", "setLoggedIn", "(Z)V", "getOnMapButtonClickListener", "setOnMapButtonClickListener", "onMapButtonClickListener", "Lic/b;", "Lic/b;", "getCompositeSubscription", "()Lic/b;", "setCompositeSubscription", "(Lic/b;)V", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "t", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "getFacilityStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "setFacilityStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;)V", "facilityStoreWrapper", "Lx8/D;", "Lx8/D;", "getFacilityActionCreator", "()Lx8/D;", "setFacilityActionCreator", "(Lx8/D;)V", "facilityActionCreator", "Lw8/q;", "LD8/e;", "Lw8/q;", "getFacilityDispatcher", "()Lw8/q;", "setFacilityDispatcher", "(Lw8/q;)V", "getFacilityDispatcher$annotations", "facilityDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "x", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "getUserStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw7/U;", "y", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1127u extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k backButton;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p079za.k facilityDetailTopView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p079za.k overViewTextView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p079za.k announcementLayout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.a<p079za.G> backClickListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<? super String, p079za.G> errorDataCallBack;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.l<? super AbstractC1127u, p079za.G> standbyPassClickListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Ka.l<? super AbstractC1127u, p079za.G> entryRequestClickListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Ka.l<? super AbstractC1127u, p079za.G> premierAccessClickListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Ka.l<? super AbstractC1127u, p079za.G> mobileOrderClickListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Ka.l<? super PremierAccessMasterV3, p079za.G> premierAccessMasterCompletionListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Ka.l<? super AbstractC1127u, p079za.G> priorityPassClickListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private P7.a facility;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Ka.a<p079za.G> onMapButtonClickListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    protected ic.b compositeSubscription;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @o7.a
    public DetailScreenStoreWrapper facilityStoreWrapper;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @o7.a
    public p070x8.D facilityActionCreator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<DetailScreen> facilityDispatcher;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.u$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Accessibility) t).N9()), Long.valueOf(((Accessibility) t2).N9()));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.u$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Announcement) t).N9()), Long.valueOf(((Announcement) t2).N9()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1127u(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.backButton = C1287j.e(this, R.id.button_back);
        this.facilityDetailTopView = C1287j.e(this, R.id.view_facility_detail_top);
        this.overViewTextView = C1287j.e(this, R.id.text_overview);
        this.announcementLayout = C1287j.e(this, R.id.layout_announcement);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.backClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.s
            @Override // Ka.a
            public final Object invoke() {
                return AbstractC1127u.t();
            }
        };
        this.errorDataCallBack = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.z((String) obj);
            }
        };
        this.standbyPassClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.P((AbstractC1127u) obj);
            }
        };
        this.entryRequestClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.y((AbstractC1127u) obj);
            }
        };
        this.premierAccessClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.L((AbstractC1127u) obj);
            }
        };
        this.mobileOrderClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.B((AbstractC1127u) obj);
            }
        };
        this.premierAccessMasterCompletionListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.M((PremierAccessMasterV3) obj);
            }
        };
        this.priorityPassClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.N((AbstractC1127u) obj);
            }
        };
        this.onMapButtonClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.k
            @Override // Ka.a
            public final Object invoke() {
                return AbstractC1127u.K();
            }
        };
        y7.a.a.a(context).k(new W0()).a(this);
        U7.M.k(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G B(AbstractC1127u it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D(PremierAccessMasterV3 premierAccessMasterV3) {
        return Boolean.valueOf(premierAccessMasterV3 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G F(AbstractC1127u abstractC1127u, PremierAccessMasterV3 premierAccessMasterV3) {
        Ka.l<? super PremierAccessMasterV3, p079za.G> lVar = abstractC1127u.premierAccessMasterCompletionListener;
        C1346t.c(premierAccessMasterV3);
        lVar.invoke(premierAccessMasterV3);
        p066w8.q.g(abstractC1127u.getFacilityDispatcher(), new Ka.a[]{abstractC1127u.getFacilityActionCreator().e()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H(AbstractC1127u abstractC1127u, Z7.g gVar) {
        abstractC1127u.isLoggedIn = gVar.f();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J(AbstractC1127u abstractC1127u, P7.a aVar) {
        abstractC1127u.facility = aVar;
        C1346t.c(aVar);
        abstractC1127u.v(aVar);
        boolean isInPark = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getIsInPark();
        g8.a openState = ((LocationState) abstractC1127u.getLocationStoreWrapper().getStore().b()).getOpenState();
        Z7.g loginSession = ((User) abstractC1127u.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        abstractC1127u.u(aVar, loginSession != null ? loginSession.f() : false, isInPark, openState);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L(AbstractC1127u it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M(PremierAccessMasterV3 it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N(AbstractC1127u it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P(AbstractC1127u it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    private final LinearLayout getAnnouncementLayout() {
        return (LinearLayout) this.announcementLayout.getValue();
    }

    private final ImageButton getBackButton() {
        return (ImageButton) this.backButton.getValue();
    }

    private final FacilityDetailTopView getFacilityDetailTopView() {
        return (FacilityDetailTopView) this.facilityDetailTopView.getValue();
    }

    private final TextView getOverViewTextView() {
        return (TextView) this.overViewTextView.getValue();
    }

    private final void setAnnouncements(P7.a facility) {
        List<Announcement> listT0;
        io.realm.W wEg = facility.Eg();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wEg) {
            String strZm = ((Announcement) obj).Zm();
            if (!(strZm == null || strZm.length() == 0)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null || (listT0 = C1321q.T0(arrayList, new b())) == null) {
            getAnnouncementLayout().setVisibility(8);
            return;
        }
        for (Announcement announcement : listT0) {
            TextView textView = new TextView(getContext());
            d1.c(textView, R.style.C4B4);
            textView.setText(announcement.Zm());
            getAnnouncementLayout().addView(textView, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t() {
        return p079za.G.a;
    }

    private final void v(P7.a facility) {
        getBackButton().setOnClickListener(new jp.tokyodisneyresort.portalapp.utils.X(this.backClickListener));
        getFacilityDetailTopView().setFacility(facility);
        d1.b(getOverViewTextView(), facility.Kb());
        setAnnouncements(facility);
    }

    public static /* synthetic */ View x(AbstractC1127u abstractC1127u, AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAllNightDayOperatingView");
        }
        if ((i2 & 4) != 0) {
            i = R.color.b4;
        }
        return abstractC1127u.w(allNightDayOperationTimeLayoutDate, str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y(AbstractC1127u it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G z(String it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    protected final void O(P7.a facility, TextView notesView) {
        C1346t.f(facility, "facility");
        C1346t.f(notesView, "notesView");
        d1.b(notesView, facility.na());
    }

    public final void Q(long id, String facilityCode, T7.h type) {
        C1346t.f(type, "type");
        if (id != -1) {
            p066w8.q.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().i(id, type)}, null, null, 6, null);
        } else if (facilityCode != null) {
            p066w8.q.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().j(facilityCode, type)}, null, null, 6, null);
        }
    }

    public final Ka.a<p079za.G> getBackClickListener() {
        return this.backClickListener;
    }

    public jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    protected final ic.b getCompositeSubscription() {
        ic.b bVar = this.compositeSubscription;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("compositeSubscription");
        return null;
    }

    public final ScrollView getContainer() {
        return (ScrollView) this.container.getValue();
    }

    public final Ka.l<AbstractC1127u, p079za.G> getEntryRequestClickListener() {
        return this.entryRequestClickListener;
    }

    public final Ka.l<String, p079za.G> getErrorDataCallBack() {
        return this.errorDataCallBack;
    }

    public final P7.a getFacility() {
        return this.facility;
    }

    public final p070x8.D getFacilityActionCreator() {
        p070x8.D d = this.facilityActionCreator;
        if (d != null) {
            return d;
        }
        C1346t.w("facilityActionCreator");
        return null;
    }

    public final p066w8.q<DetailScreen> getFacilityDispatcher() {
        p066w8.q<DetailScreen> qVar = this.facilityDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("facilityDispatcher");
        return null;
    }

    public final DetailScreenStoreWrapper getFacilityStoreWrapper() {
        DetailScreenStoreWrapper detailScreenStoreWrapper = this.facilityStoreWrapper;
        if (detailScreenStoreWrapper != null) {
            return detailScreenStoreWrapper;
        }
        C1346t.w("facilityStoreWrapper");
        return null;
    }

    public final w7.U getGaTracker() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    protected final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    public final LocationStoreWrapper getLocationStoreWrapper() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final Ka.l<AbstractC1127u, p079za.G> getMobileOrderClickListener() {
        return this.mobileOrderClickListener;
    }

    public final Ka.a<p079za.G> getOnMapButtonClickListener() {
        return this.onMapButtonClickListener;
    }

    public final Ka.l<AbstractC1127u, p079za.G> getPremierAccessClickListener() {
        return this.premierAccessClickListener;
    }

    public final void getPremierAccessMaster() {
        p066w8.q.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().g()}, null, null, 6, null);
    }

    public final Ka.l<PremierAccessMasterV3, p079za.G> getPremierAccessMasterCompletionListener() {
        return this.premierAccessMasterCompletionListener;
    }

    public final Ka.l<AbstractC1127u, p079za.G> getPriorityPassClickListener() {
        return this.priorityPassClickListener;
    }

    public final Ka.l<AbstractC1127u, p079za.G> getStandbyPassClickListener() {
        return this.standbyPassClickListener;
    }

    public final UserStoreWrapper getUserStoreWrapper() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCompositeSubscription(new ic.b());
        ic.b compositeSubscription = getCompositeSubscription();
        Tb.c<R> cVarF = getFacilityStoreWrapper().getStore().b.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.J(this.a, (P7.a) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.l
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC1127u.C(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(compositeSubscription, hVarV);
        ic.b compositeSubscription2 = getCompositeSubscription();
        hc.a<PremierAccessMasterV3> aVar = getFacilityStoreWrapper().getStore().c;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.D((PremierAccessMasterV3) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.n
            @Override // Xb.d
            public final Object a(Object obj) {
                return AbstractC1127u.E(lVar2, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.F(this.a, (PremierAccessMasterV3) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.p
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC1127u.G(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(compositeSubscription2, hVarV2);
        ic.b compositeSubscription3 = getCompositeSubscription();
        Tb.c<R> cVarF3 = getUserStoreWrapper().getUserStore().c.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC1127u.H(this.a, (Z7.g) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.r
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC1127u.I(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(compositeSubscription3, hVarV3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCompositeSubscription().d();
    }

    protected final void r(P7.a facility, LinearLayout explanationItemLayout) {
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
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        explanationItemLayout.addView(new L8.F(context, R.string.label_details_accessibilities, arrayList));
    }

    protected final void s(P7.a facility, LinearLayout explanationItemLayout) {
        C1346t.f(facility, "facility");
        C1346t.f(explanationItemLayout, "explanationItemLayout");
        List<String> listD = C1952v.d(facility);
        if (listD.isEmpty()) {
            listD = null;
        }
        if (listD != null) {
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            explanationItemLayout.addView(new L8.F(context, R.string.label_details_good_to_know, listD));
        }
    }

    public final void setBackButtonIcon(Integer id) {
        getBackButton().setImageResource(id != null ? id.intValue() : R.drawable.icon_close_03);
    }

    public final void setBackClickListener(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.backClickListener = aVar;
    }

    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    protected final void setCompositeSubscription(ic.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.compositeSubscription = bVar;
    }

    public final void setEntryRequestClickListener(Ka.l<? super AbstractC1127u, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.entryRequestClickListener = lVar;
    }

    public final void setErrorDataCallBack(Ka.l<? super String, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.errorDataCallBack = lVar;
    }

    public final void setFacility(P7.a aVar) {
        this.facility = aVar;
    }

    public final void setFacilityActionCreator(p070x8.D d) {
        C1346t.f(d, "<set-?>");
        this.facilityActionCreator = d;
    }

    public final void setFacilityDispatcher(p066w8.q<DetailScreen> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.facilityDispatcher = qVar;
    }

    public final void setFacilityStoreWrapper(DetailScreenStoreWrapper detailScreenStoreWrapper) {
        C1346t.f(detailScreenStoreWrapper, "<set-?>");
        this.facilityStoreWrapper = detailScreenStoreWrapper;
    }

    public final void setGaTracker(w7.U u) {
        C1346t.f(u, "<set-?>");
        this.gaTracker = u;
    }

    public final void setLocationStoreWrapper(LocationStoreWrapper locationStoreWrapper) {
        C1346t.f(locationStoreWrapper, "<set-?>");
        this.locationStoreWrapper = locationStoreWrapper;
    }

    public final void setLoggedIn(boolean z) {
        this.isLoggedIn = z;
    }

    public final void setMobileOrderClickListener(Ka.l<? super AbstractC1127u, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.mobileOrderClickListener = lVar;
    }

    public final void setOnMapButtonClickListener(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onMapButtonClickListener = aVar;
    }

    public final void setPremierAccessClickListener(Ka.l<? super AbstractC1127u, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.premierAccessClickListener = lVar;
    }

    public final void setPremierAccessMasterCompletionListener(Ka.l<? super PremierAccessMasterV3, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.premierAccessMasterCompletionListener = lVar;
    }

    public final void setPriorityPassClickListener(Ka.l<? super AbstractC1127u, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.priorityPassClickListener = lVar;
    }

    public final void setStandbyPassClickListener(Ka.l<? super AbstractC1127u, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.standbyPassClickListener = lVar;
    }

    public final void setUserStoreWrapper(UserStoreWrapper userStoreWrapper) {
        C1346t.f(userStoreWrapper, "<set-?>");
        this.userStoreWrapper = userStoreWrapper;
    }

    public abstract void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState);

    /* JADX WARN: Multi-variable type inference failed */
    protected final View w(AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate, String operatingStatus, int operatingMessageColor) {
        C1346t.f(allNightDayOperationTimeLayoutDate, "allNightDayOperationTimeLayoutDate");
        View viewInflate = this.layoutInflater.inflate(R.layout.layout_all_night_day_operation, (ViewGroup) this, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView");
        AllNightDayOperationTimeLayoutView allNightDayOperationTimeLayoutView = (AllNightDayOperationTimeLayoutView) viewInflate;
        allNightDayOperationTimeLayoutView.setOperationData(allNightDayOperationTimeLayoutDate);
        TextView textView = allNightDayOperationTimeLayoutView.getBinding().A;
        C1346t.c(textView);
        d1.j(textView, operatingStatus);
        d1.d(textView, operatingMessageColor);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    public static /* synthetic */ void getFacilityDispatcher$annotations() {
    }
}
