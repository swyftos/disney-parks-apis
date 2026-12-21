package jp.tokyodisneyresort.portalapp.ui.details;

import C8.DetailScreen;
import Y7.LoginSession;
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
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.di.modules.Y0;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5750w;
import p311xa.f1;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b%\u0010&J/\u0010-\u001a\u00020\f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R\u001b\u0010B\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b@\u0010AR\u001b\u0010F\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010ER\u001a\u0010L\u001a\u00020G8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\f0M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR.\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R.\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010W\u001a\u0004\b^\u0010Y\"\u0004\b_\u0010[R.\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010W\u001a\u0004\bb\u0010Y\"\u0004\bc\u0010[R.\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010W\u001a\u0004\bf\u0010Y\"\u0004\bg\u0010[R.\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010W\u001a\u0004\bj\u0010Y\"\u0004\bk\u0010[R.\u0010q\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010W\u001a\u0004\bo\u0010Y\"\u0004\bp\u0010[R.\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010W\u001a\u0004\bs\u0010Y\"\u0004\bt\u0010[R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010\u000eR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010{8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R+\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\f0M8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\"\u0010O\u001a\u0005\b\u0089\u0001\u0010Q\"\u0005\b\u008a\u0001\u0010SR)\u0010\u0092\u0001\u001a\u00030\u008c\u00018\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0005\b \u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u009a\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R)\u0010¡\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b-\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R7\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030£\u00010¢\u00018\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\b\r\u0010¤\u0001\u0012\u0005\b©\u0001\u0010\u0011\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010²\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010º\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010Á\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001¨\u0006Â\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/t;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LM7/a;", "facility", "Lza/G;", "v", "(LM7/a;)V", "setAnnouncements", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "id", "", "facilityCode", "LQ7/h;", "type", "O", "(JLjava/lang/String;LQ7/h;)V", "setBackButtonIcon", "(Ljava/lang/Integer;)V", "getPremierAccessMaster", "Landroid/widget/LinearLayout;", "explanationItemLayout", "s", "(LM7/a;Landroid/widget/LinearLayout;)V", "r", "Landroid/widget/TextView;", "notesView", "M", "(LM7/a;Landroid/widget/TextView;)V", "facilityInfo", "", "isLoggedIn", "isInPark", "Lf8/a;", "openState", "u", "(LM7/a;ZZLf8/a;)V", "Landroid/widget/ScrollView;", "a", "Lza/k;", "getContainer", "()Landroid/widget/ScrollView;", "container", "Landroid/widget/ImageButton;", "b", "getBackButton", "()Landroid/widget/ImageButton;", "backButton", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "c", "getFacilityDetailTopView", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "facilityDetailTopView", "d", "getOverViewTextView", "()Landroid/widget/TextView;", "overViewTextView", "e", "getAnnouncementLayout", "()Landroid/widget/LinearLayout;", "announcementLayout", "Landroid/view/LayoutInflater;", "f", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "layoutInflater", "Lkotlin/Function0;", "g", "LKa/a;", "getBackClickListener", "()LKa/a;", "setBackClickListener", "(LKa/a;)V", "backClickListener", "Lkotlin/Function1;", "h", "LKa/l;", "getErrorDataCallBack", "()LKa/l;", "setErrorDataCallBack", "(LKa/l;)V", "errorDataCallBack", "i", "getStandbyPassClickListener", "setStandbyPassClickListener", "standbyPassClickListener", "j", "getEntryRequestClickListener", "setEntryRequestClickListener", "entryRequestClickListener", "k", "getPremierAccessClickListener", "setPremierAccessClickListener", "premierAccessClickListener", "l", "getMobileOrderClickListener", "setMobileOrderClickListener", "mobileOrderClickListener", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "m", "getPremierAccessMasterCompletionListener", "setPremierAccessMasterCompletionListener", "premierAccessMasterCompletionListener", "n", "getPriorityPassClickListener", "setPriorityPassClickListener", "priorityPassClickListener", "o", "LM7/a;", "getFacility", "()LM7/a;", "setFacility", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "p", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "q", "Z", "y", "()Z", "setLoggedIn", "(Z)V", "getOnMapButtonClickListener", "setOnMapButtonClickListener", "onMapButtonClickListener", "Lic/b;", "Lic/b;", "getCompositeSubscription", "()Lic/b;", "setCompositeSubscription", "(Lic/b;)V", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "t", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "getFacilityStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "setFacilityStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;)V", "facilityStoreWrapper", "Lw8/D;", "Lw8/D;", "getFacilityActionCreator", "()Lw8/D;", "setFacilityActionCreator", "(Lw8/D;)V", "facilityActionCreator", "Lv8/r;", "LC8/e;", "Lv8/r;", "getFacilityDispatcher", "()Lv8/r;", "setFacilityDispatcher", "(Lv8/r;)V", "getFacilityDispatcher$annotations", "facilityDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "w", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "x", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "getUserStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Ls7/U;", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4217t extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p337za.k backButton;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityDetailTopView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p337za.k overViewTextView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p337za.k announcementLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> backClickListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super String, p337za.G> errorDataCallBack;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super AbstractC4217t, p337za.G> standbyPassClickListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super AbstractC4217t, p337za.G> entryRequestClickListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super AbstractC4217t, p337za.G> premierAccessClickListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super AbstractC4217t, p337za.G> mobileOrderClickListener;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super PremierAccessMasterV3, p337za.G> premierAccessMasterCompletionListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super AbstractC4217t, p337za.G> priorityPassClickListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private M7.a facility;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onMapButtonClickListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    protected ic.b compositeSubscription;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DetailScreenStoreWrapper facilityStoreWrapper;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p296w8.D facilityActionCreator;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<DetailScreen> facilityDispatcher;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p243s7.U gaTracker;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.t$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Accessibility) t10).U9()), Long.valueOf(((Accessibility) t11).U9()));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.t$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Announcement) t10).U9()), Long.valueOf(((Announcement) t11).U9()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4217t(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.container = C4382l.e(this, R$id.container);
        this.backButton = C4382l.e(this, R$id.button_back);
        this.facilityDetailTopView = C4382l.e(this, R$id.view_facility_detail_top);
        this.overViewTextView = C4382l.e(this, R$id.text_overview);
        this.announcementLayout = C4382l.e(this, R$id.layout_announcement);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.backClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.r
            @Override // Ka.a
            public final Object invoke() {
                return AbstractC4217t.t();
            }
        };
        this.errorDataCallBack = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.x((String) obj);
            }
        };
        this.standbyPassClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.N((AbstractC4217t) obj);
            }
        };
        this.entryRequestClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.w((AbstractC4217t) obj);
            }
        };
        this.premierAccessClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.J((AbstractC4217t) obj);
            }
        };
        this.mobileOrderClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.z((AbstractC4217t) obj);
            }
        };
        this.premierAccessMasterCompletionListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.K((PremierAccessMasterV3) obj);
            }
        };
        this.priorityPassClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.L((AbstractC4217t) obj);
            }
        };
        this.onMapButtonClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.j
            @Override // Ka.a
            public final Object invoke() {
                return AbstractC4217t.I();
            }
        };
        p269u7.a.INSTANCE.a(context).j(new Y0()).a(this);
        p311xa.N.k(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G A(AbstractC4217t abstractC4217t, M7.a aVar) {
        abstractC4217t.facility = aVar;
        C4448t.c(aVar);
        abstractC4217t.v(aVar);
        boolean isInPark = abstractC4217t.getLocationStoreWrapper().getStore().b().getIsInPark();
        OpenState openState = abstractC4217t.getLocationStoreWrapper().getStore().b().getOpenState();
        LoginSession loginSession = abstractC4217t.getUserStoreWrapper().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        LinearLayout linearLayout = (LinearLayout) abstractC4217t.findViewById(R$id.explanation_item);
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        abstractC4217t.u(aVar, zF, isInPark, openState);
        if (linearLayout != null) {
            View viewFindViewById = abstractC4217t.findViewById(R$id.overview_layout);
            C4448t.e(viewFindViewById, "findViewById(...)");
            K8.F.a(viewFindViewById, linearLayout, aVar.ua());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C(PremierAccessMasterV3 premierAccessMasterV3) {
        return Boolean.valueOf(premierAccessMasterV3 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E(AbstractC4217t abstractC4217t, PremierAccessMasterV3 premierAccessMasterV3) {
        Ka.l<? super PremierAccessMasterV3, p337za.G> lVar = abstractC4217t.premierAccessMasterCompletionListener;
        C4448t.c(premierAccessMasterV3);
        lVar.invoke(premierAccessMasterV3);
        p283v8.r.g(abstractC4217t.getFacilityDispatcher(), new Ka.a[]{abstractC4217t.getFacilityActionCreator().e()}, null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G G(AbstractC4217t abstractC4217t, LoginSession loginSession) {
        abstractC4217t.isLoggedIn = loginSession.f();
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G J(AbstractC4217t it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K(PremierAccessMasterV3 it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G L(AbstractC4217t it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G N(AbstractC4217t it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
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

    private final void setAnnouncements(M7.a facility) {
        List<Announcement> listT0;
        io.realm.W<Announcement> wXg = facility.Xg();
        ArrayList arrayList = new ArrayList();
        for (Announcement announcement : wXg) {
            String strFn = announcement.Fn();
            if (!(strFn == null || strFn.length() == 0)) {
                arrayList.add(announcement);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null || (listT0 = C4423q.T0(arrayList, new b())) == null) {
            getAnnouncementLayout().setVisibility(8);
            return;
        }
        for (Announcement announcement2 : listT0) {
            TextView textView = new TextView(getContext());
            f1.c(textView, R$style.C4B4);
            textView.setText(announcement2.Fn());
            getAnnouncementLayout().addView(textView, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G t() {
        return p337za.G.f62060a;
    }

    private final void v(M7.a facility) {
        getBackButton().setOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Z(this.backClickListener));
        getFacilityDetailTopView().setFacility(facility);
        f1.b(getOverViewTextView(), facility.Vb());
        setAnnouncements(facility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G w(AbstractC4217t it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G x(String it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G z(AbstractC4217t it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    protected final void M(M7.a facility, TextView notesView) {
        C4448t.f(facility, "facility");
        C4448t.f(notesView, "notesView");
        f1.b(notesView, facility.ua());
    }

    public final void O(long id, String facilityCode, Q7.h type) {
        C4448t.f(type, "type");
        if (id != -1) {
            p283v8.r.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().i(id, type)}, null, null, 6, null);
        } else if (facilityCode != null) {
            p283v8.r.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().j(facilityCode, type)}, null, null, 6, null);
        }
    }

    public final Ka.a<p337za.G> getBackClickListener() {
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
        C4448t.w("compositeSubscription");
        return null;
    }

    public final ScrollView getContainer() {
        return (ScrollView) this.container.getValue();
    }

    public final Ka.l<AbstractC4217t, p337za.G> getEntryRequestClickListener() {
        return this.entryRequestClickListener;
    }

    public final Ka.l<String, p337za.G> getErrorDataCallBack() {
        return this.errorDataCallBack;
    }

    public final M7.a getFacility() {
        return this.facility;
    }

    public final p296w8.D getFacilityActionCreator() {
        p296w8.D d10 = this.facilityActionCreator;
        if (d10 != null) {
            return d10;
        }
        C4448t.w("facilityActionCreator");
        return null;
    }

    public final p283v8.r<DetailScreen> getFacilityDispatcher() {
        p283v8.r<DetailScreen> rVar = this.facilityDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("facilityDispatcher");
        return null;
    }

    public final DetailScreenStoreWrapper getFacilityStoreWrapper() {
        DetailScreenStoreWrapper detailScreenStoreWrapper = this.facilityStoreWrapper;
        if (detailScreenStoreWrapper != null) {
            return detailScreenStoreWrapper;
        }
        C4448t.w("facilityStoreWrapper");
        return null;
    }

    public final p243s7.U getGaTracker() {
        p243s7.U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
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
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final Ka.l<AbstractC4217t, p337za.G> getMobileOrderClickListener() {
        return this.mobileOrderClickListener;
    }

    public final Ka.a<p337za.G> getOnMapButtonClickListener() {
        return this.onMapButtonClickListener;
    }

    public final Ka.l<AbstractC4217t, p337za.G> getPremierAccessClickListener() {
        return this.premierAccessClickListener;
    }

    public final void getPremierAccessMaster() {
        p283v8.r.g(getFacilityDispatcher(), new Ka.a[]{getFacilityActionCreator().g()}, null, null, 6, null);
    }

    public final Ka.l<PremierAccessMasterV3, p337za.G> getPremierAccessMasterCompletionListener() {
        return this.premierAccessMasterCompletionListener;
    }

    public final Ka.l<AbstractC4217t, p337za.G> getPriorityPassClickListener() {
        return this.priorityPassClickListener;
    }

    public final Ka.l<AbstractC4217t, p337za.G> getStandbyPassClickListener() {
        return this.standbyPassClickListener;
    }

    public final UserStoreWrapper getUserStoreWrapper() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCompositeSubscription(new ic.b());
        ic.b compositeSubscription = getCompositeSubscription();
        Tb.c<R> cVarF = getFacilityStoreWrapper().getStore().f1254b.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.A(this.f43605a, (M7.a) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.k
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC4217t.B(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(compositeSubscription, hVarV);
        ic.b compositeSubscription2 = getCompositeSubscription();
        hc.a<PremierAccessMasterV3> aVar = getFacilityStoreWrapper().getStore().f1255c;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.C((PremierAccessMasterV3) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.details.m
            @Override // Xb.d
            public final Object a(Object obj) {
                return AbstractC4217t.D(lVar2, obj);
            }
        }).f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.E(this.f43733a, (PremierAccessMasterV3) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.o
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC4217t.F(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(compositeSubscription2, hVarV2);
        ic.b compositeSubscription3 = getCompositeSubscription();
        Tb.c<R> cVarF3 = getUserStoreWrapper().getUserStore().f1217c.f(new E0());
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.details.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AbstractC4217t.G(this.f43737a, (LoginSession) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.details.q
            @Override // Xb.b
            public final void a(Object obj) {
                AbstractC4217t.H(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(compositeSubscription3, hVarV3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCompositeSubscription().d();
    }

    protected final void r(M7.a facility, LinearLayout explanationItemLayout) {
        List listT0;
        C4448t.f(facility, "facility");
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        io.realm.W<Accessibility> wAb = facility.ab();
        if (wAb.isEmpty()) {
            wAb = null;
        }
        if (wAb == null || (listT0 = C4423q.T0(wAb, new a())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(C4423q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Accessibility) it.next()).getName());
        }
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        explanationItemLayout.addView(new K8.G(context, R$string.label_details_accessibilities, arrayList));
    }

    protected final void s(M7.a facility, LinearLayout explanationItemLayout) {
        C4448t.f(facility, "facility");
        C4448t.f(explanationItemLayout, "explanationItemLayout");
        List<String> listD = C5750w.d(facility);
        if (listD.isEmpty()) {
            listD = null;
        }
        if (listD != null) {
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            explanationItemLayout.addView(new K8.G(context, R$string.label_details_good_to_know, listD));
        }
    }

    public final void setBackButtonIcon(Integer id) {
        getBackButton().setImageResource(id != null ? id.intValue() : R$drawable.icon_close_03);
    }

    public final void setBackClickListener(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.backClickListener = aVar;
    }

    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    protected final void setCompositeSubscription(ic.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.compositeSubscription = bVar;
    }

    public final void setEntryRequestClickListener(Ka.l<? super AbstractC4217t, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.entryRequestClickListener = lVar;
    }

    public final void setErrorDataCallBack(Ka.l<? super String, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.errorDataCallBack = lVar;
    }

    public final void setFacility(M7.a aVar) {
        this.facility = aVar;
    }

    public final void setFacilityActionCreator(p296w8.D d10) {
        C4448t.f(d10, "<set-?>");
        this.facilityActionCreator = d10;
    }

    public final void setFacilityDispatcher(p283v8.r<DetailScreen> rVar) {
        C4448t.f(rVar, "<set-?>");
        this.facilityDispatcher = rVar;
    }

    public final void setFacilityStoreWrapper(DetailScreenStoreWrapper detailScreenStoreWrapper) {
        C4448t.f(detailScreenStoreWrapper, "<set-?>");
        this.facilityStoreWrapper = detailScreenStoreWrapper;
    }

    public final void setGaTracker(p243s7.U u10) {
        C4448t.f(u10, "<set-?>");
        this.gaTracker = u10;
    }

    public final void setLocationStoreWrapper(LocationStoreWrapper locationStoreWrapper) {
        C4448t.f(locationStoreWrapper, "<set-?>");
        this.locationStoreWrapper = locationStoreWrapper;
    }

    public final void setLoggedIn(boolean z10) {
        this.isLoggedIn = z10;
    }

    public final void setMobileOrderClickListener(Ka.l<? super AbstractC4217t, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.mobileOrderClickListener = lVar;
    }

    public final void setOnMapButtonClickListener(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onMapButtonClickListener = aVar;
    }

    public final void setPremierAccessClickListener(Ka.l<? super AbstractC4217t, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.premierAccessClickListener = lVar;
    }

    public final void setPremierAccessMasterCompletionListener(Ka.l<? super PremierAccessMasterV3, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.premierAccessMasterCompletionListener = lVar;
    }

    public final void setPriorityPassClickListener(Ka.l<? super AbstractC4217t, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.priorityPassClickListener = lVar;
    }

    public final void setStandbyPassClickListener(Ka.l<? super AbstractC4217t, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.standbyPassClickListener = lVar;
    }

    public final void setUserStoreWrapper(UserStoreWrapper userStoreWrapper) {
        C4448t.f(userStoreWrapper, "<set-?>");
        this.userStoreWrapper = userStoreWrapper;
    }

    public abstract void u(M7.a facilityInfo, boolean isLoggedIn, boolean isInPark, OpenState openState);

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    public static /* synthetic */ void getFacilityDispatcher$annotations() {
    }
}
