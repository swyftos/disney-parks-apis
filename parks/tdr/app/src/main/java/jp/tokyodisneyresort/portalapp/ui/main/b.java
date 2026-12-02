package jp.tokyodisneyresort.portalapp.ui.main;

import B8.a;
import D8.C0313o;
import D8.LocationState;
import D8.MainMapScreen;
import D8.User;
import L8.Y;
import O7.N;
import O7.y0;
import U7.C1936n;
import U7.C1940p;
import U7.D0;
import U7.P0;
import U7.q1;
import U7.s1;
import Y8.ShowDialogEvent;
import Y8.UpdateBottomSheetEvent;
import Y8.k;
import Y8.v;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnticipateOvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.braze.events.ContentCardsUpdatedEvent;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.material.tabs.TabLayout;
import io.realm.F;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.f0;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.C2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ReloadButtonBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import jp.tokyodisneyresort.portalapp.ui.main.b;
import jp.tokyodisneyresort.portalapp.ui.main.list.ListModeView;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import jp.tokyodisneyresort.portalapp.ui.main.my.MyTabContentView;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.utils.A0;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.T;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.z0;
import n0.Q;
import n0.W;
import n0.b0;
import n0.g0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p042o9.N1;
import p042o9.V1;
import p042o9.X1;
import p042o9.Y1;
import p045p9.u;
import p058ta.h;
import p070x8.C1830s1;
import p070x8.F1;
import p070x8.o4;
import p079za.G;
import p079za.q;
import w7.U;
import x7.x5;

/* JADX INFO: compiled from: MainMapFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 ¨\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002kqB\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ=\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\tJ\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\tJ\u0015\u0010/\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b/\u0010#J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\tJ\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0011¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\n¢\u0006\u0004\b7\u0010\tJ\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J-\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010=\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\n2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010\tJ-\u0010O\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010L\u001a\u00020K2\u000e\b\u0002\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0M¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\n¢\u0006\u0004\bQ\u0010\tJ\r\u0010S\u001a\u00020R¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020R¢\u0006\u0004\bU\u0010TJ\u000f\u0010V\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\tJ\u000f\u0010W\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010\tJ\u000f\u0010X\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010\tJ\u000f\u0010Y\u001a\u00020\nH\u0016¢\u0006\u0004\bY\u0010\tJ\u000f\u0010Z\u001a\u00020\nH\u0016¢\u0006\u0004\bZ\u0010\tJ\u0017\u0010\\\u001a\u00020\n2\u0006\u0010[\u001a\u00020@H\u0016¢\u0006\u0004\b\\\u0010IJ\u000f\u0010]\u001a\u00020\nH\u0016¢\u0006\u0004\b]\u0010\tJ)\u0010c\u001a\u00020\n2\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020^2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010g\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bi\u0010hJ\u0019\u0010j\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bj\u0010hJ\u0019\u0010k\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bk\u0010hJ\u0019\u0010l\u001a\u00020\n2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bl\u0010hR\u0016\u0010o\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020u0t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u001c\u0010}\u001a\b\u0012\u0004\u0012\u00020z0y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R'\u0010\u0084\u0001\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\bg\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R7\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\bi\u0010\u008f\u0001\u0012\u0005\b\u0094\u0001\u0010\t\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u009d\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R)\u0010¤\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\bl\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R8\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b¦\u0001\u0010\u008f\u0001\u0012\u0005\b©\u0001\u0010\t\u001a\u0006\b§\u0001\u0010\u0091\u0001\"\u0006\b¨\u0001\u0010\u0093\u0001R7\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\bj\u0010\u008f\u0001\u0012\u0005\b®\u0001\u0010\t\u001a\u0006\b¬\u0001\u0010\u0091\u0001\"\u0006\b\u00ad\u0001\u0010\u0093\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¿\u0001\u001a\u00030¸\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Ç\u0001\u001a\u00030À\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u0010Ï\u0001\u001a\u00030È\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R*\u0010×\u0001\u001a\u00030Ð\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R*\u0010ß\u0001\u001a\u00030Ø\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R*\u0010ç\u0001\u001a\u00030à\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R%\u0010ì\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0005\u0012\u00030é\u00010è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001a\u0010ð\u0001\u001a\u00030í\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R!\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030ò\u00010ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R!\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b÷\u0001\u0010ô\u0001R!\u0010û\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0001\u0010ô\u0001R!\u0010þ\u0001\u001a\n\u0012\u0005\u0012\u00030ü\u00010ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bý\u0001\u0010ô\u0001R!\u0010\u0081\u0002\u001a\n\u0012\u0005\u0012\u00030ÿ\u00010ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0002\u0010ô\u0001R!\u0010\u0084\u0002\u001a\n\u0012\u0005\u0012\u00030\u0082\u00020ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0002\u0010ô\u0001R!\u0010\u0087\u0002\u001a\n\u0012\u0005\u0012\u00030\u0085\u00020ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0002\u0010ô\u0001R\u001a\u0010\u008b\u0002\u001a\u00030\u0088\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001c\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R/\u0010\u0096\u0002\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002\"\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001b\u0010\u0099\u0002\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001a\u0010\u009b\u0002\u001a\u00030\u0088\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u008a\u0002R\u0019\u0010\u009e\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010 \u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010\u009d\u0002R0\u0010§\u0002\u001a\u0005\u0018\u00010¡\u00022\n\u0010¢\u0002\u001a\u0005\u0018\u00010¡\u00028\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002¨\u0006©\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/b;", "Landroidx/fragment/app/Fragment;", "Lo9/a;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/b;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "<init>", "()V", "Lza/G;", "F3", "F2", "Lta/h;", "tab", "Lh9/b;", "filter", "", "LP7/e;", "reservations", "Lg8/a;", "openState", "D3", "(Lta/h;Lh9/b;Ljava/util/List;Lg8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "m2", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "l2", "M1", "y2", "q2", "LO7/N;", "parkType", "L1", "(LO7/N;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "G1", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "q1", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "D1", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "u1", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "A2", "t2", "O1", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "E1", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "Lcom/google/android/gms/maps/model/f;", "F1", "()Ljava/util/List;", "o2", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", "", "state", "Lkotlin/Function0;", "onPageChanged", "A3", "(Lta/h;JLKa/a;)V", "K1", "", "o1", "()Z", "N1", "onResume", "onPause", "onStop", "onDestroyView", "onDestroy", "outState", "onSaveInstanceState", "onLowMemory", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "LO7/l;", "facilityCategory", "e", "(LO7/l;)V", "g", "k", "a", "i", "Lx7/x5;", "Lx7/x5;", "binding", "Lo9/X1;", "b", "Lo9/X1;", "tabContentPagerAdapter", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "Landroid/widget/FrameLayout;", "c", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "bottomSheetBehavior", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior;", "Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "d", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior;", "reloadButtonBehavior", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "B1", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;", "setMapStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainMapStoreWrapper;)V", "mapStoreWrapper", "Lx8/F1;", "f", "Lx8/F1;", "A1", "()Lx8/F1;", "setMapActionCreator", "(Lx8/F1;)V", "mapActionCreator", "Lw8/q;", "LD8/w;", "Lw8/q;", "r1", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lx8/o4;", "h", "Lx8/o4;", "H1", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "J1", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "LD8/O;", "j", "I1", "setUserAsyncDispatcher", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "LD8/u;", "y1", "setLocationDispatcher", "getLocationDispatcher$annotations", "locationDispatcher", "Lx8/s1;", "l", "Lx8/s1;", "x1", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "m", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "z1", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "n", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "v1", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "setFilterStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)V", "filterStoreWrapper", "Lw7/U;", "o", "Lw7/U;", "w1", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lv9/q;", "p", "Lv9/q;", "C1", "()Lv9/q;", "setPlayTabScreenDelegate", "(Lv9/q;)V", "playTabScreenDelegate", "Lq9/q;", "q", "Lq9/q;", "t1", "()Lq9/q;", "setEatTabScreenDelegate", "(Lq9/q;)V", "eatTabScreenDelegate", "Lp9/u;", "r", "Lp9/u;", "s1", "()Lp9/u;", "setBuyTabScreenDelegate", "(Lp9/u;)V", "buyTabScreenDelegate", "", "Lo9/Y1;", "s", "Ljava/util/Map;", "tabScreenDelegateMap", "Lio/realm/M;", "t", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "u", "Lio/realm/f0;", "reservationsRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "v", "entryRequestOfferRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "w", "facilitiesRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "x", "fastPassStandardRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "y", "fastPassNonStandardRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "z", "userInfoRealmObjectRealmResult", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "A", "moblieOrderOrderInfoRealmResult", "Lic/b;", "B", "Lic/b;", "subscriptions", "Ljp/tokyodisneyresort/portalapp/ui/main/b$b;", "C", "Ljp/tokyodisneyresort/portalapp/ui/main/b$b;", "onChangeTabListener", "D", "LKa/a;", "getOnMapInitializedListener", "()LKa/a;", "z2", "(LKa/a;)V", "onMapInitializedListener", "E", "LO7/l;", "contentSelectedCategory", "F", "myTabEventSubscription", "G", "Z", "isNeedRefreshMyTab", "H", "enableMapStatusBarRules", "", "value", "I", "Ljava/lang/String;", "x2", "(Ljava/lang/String;)V", "gaAction", "J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends Fragment implements InterfaceC1457a, InterfaceC1291m, jp.tokyodisneyresort.portalapp.ui.entryrequest.d, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, jp.tokyodisneyresort.portalapp.ui.prioritypass.b, InterfaceC1272b0 {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private f0<MobileOrderOrderInfo> moblieOrderOrderInfoRealmResult;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private InterfaceC0120b onChangeTabListener;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private O7.l contentSelectedCategory;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private ic.b myTabEventSubscription;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean isNeedRefreshMyTab;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean enableMapStatusBarRules;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String gaAction;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private x5 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private X1 tabContentPagerAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private CustomBottomSheetBehavior<FrameLayout> bottomSheetBehavior;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ReloadButtonBehavior<ReloadButton> reloadButtonBehavior;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public MainMapStoreWrapper mapStoreWrapper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public F1 mapActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<MainMapScreen> asyncDispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public FilterStoreWrapper filterStoreWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @o7.a
    public p063v9.q playTabScreenDelegate;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @o7.a
    public p048q9.q eatTabScreenDelegate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @o7.a
    public u buyTabScreenDelegate;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private f0<ReservationHistoriesResponseV2> reservationsRealmResult;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private f0<EntryRequestOfferHistoryV2> entryRequestOfferRealmResult;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private f0<FacilitiesResponseV4> facilitiesRealmResult;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private f0<FastPassStandardV2> fastPassStandardRealmResult;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private f0<FastPassNonStandardV3> fastPassNonStandardRealmResult;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private f0<UserInfoRealmObject> userInfoRealmObjectRealmResult;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Map<p058ta.h, Y1> tabScreenDelegateMap = new LinkedHashMap();

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Ka.a<G> onMapInitializedListener = new Ka.a() { // from class: o9.m1
        @Override // Ka.a
        public final Object invoke() {
            return b.k2();
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/b$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "a", "()Ljp/tokyodisneyresort/portalapp/ui/main/b;", "", "TAG", "Ljava/lang/String;", "", "MARKER_UPDATE_TIME_SPAN_MS", "J", "", "REQUEST_FILTER", "I", "REQUEST_INTERVAL_MILLISECONDS", "ERROR_TAG_CHECK_HAS_VISITED_TICKET", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final b a() {
            return new b();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/b$b;", "", "Lza/G;", "F", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface InterfaceC0120b {
        void F();
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[N1.values().length];
            try {
                iArr2[N1.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[N1.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[N1.FULL_MAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[N1.MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[p058ta.h.values().length];
            try {
                iArr3[p058ta.h.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[p058ta.h.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomBottomSheetBehavior customBottomSheetBehavior = b.this.bottomSheetBehavior;
            if (customBottomSheetBehavior == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior = null;
            }
            customBottomSheetBehavior.i0(5L);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ b b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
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

        public g(View view, b bVar) {
            this.a = view;
            this.b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            x5 x5Var = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            x5 x5Var2 = this.b.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var2;
            }
            x5Var.C.d0(((LocationState) this.b.z1().getStore().b()).getLatlng());
        }
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$h", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements ViewTreeObserver.OnGlobalLayoutListener {
        h() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            x5 x5Var = b.this.binding;
            x5 x5Var2 = null;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            x5Var.w.setClickable(false);
            x5 x5Var3 = b.this.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
            } else {
                x5Var2 = x5Var3;
            }
            x5Var2.A.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$i", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;", "", "newState", "Lza/G;", "a", "(J)V", "", "slideOffset", "b", "(F)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements CustomBottomSheetBehavior.b {
        i() {
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior.b
        public void a(long newState) {
            String str;
            x5 x5Var = b.this.binding;
            ReloadButtonBehavior reloadButtonBehavior = null;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            x5Var.w.setClickable(newState == 3);
            if (newState == 5) {
                ReloadButtonBehavior reloadButtonBehavior2 = b.this.reloadButtonBehavior;
                if (reloadButtonBehavior2 == null) {
                    C1346t.w("reloadButtonBehavior");
                    reloadButtonBehavior2 = null;
                }
                reloadButtonBehavior2.L();
            }
            b bVar = b.this;
            if (newState == 3 || newState == 4) {
                str = "up";
            } else {
                str = newState == 5 ? "down" : null;
            }
            bVar.x2(str);
            CustomBottomSheetBehavior customBottomSheetBehavior = b.this.bottomSheetBehavior;
            if (customBottomSheetBehavior == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior = null;
            }
            if (customBottomSheetBehavior.getIsShowReloadButtonByAnchorPosition() && newState == 3) {
                ReloadButtonBehavior reloadButtonBehavior3 = b.this.reloadButtonBehavior;
                if (reloadButtonBehavior3 == null) {
                    C1346t.w("reloadButtonBehavior");
                } else {
                    reloadButtonBehavior = reloadButtonBehavior3;
                }
                reloadButtonBehavior.O();
            }
            b.this.F3();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003a  */
        @Override // jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior.b
        public void b(float slideOffset) {
            Context context = b.this.getContext();
            if (context != null) {
                b bVar = b.this;
                ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                CustomBottomSheetBehavior customBottomSheetBehavior = bVar.bottomSheetBehavior;
                x5 x5Var = null;
                if (customBottomSheetBehavior == null) {
                    C1346t.w("bottomSheetBehavior");
                    customBottomSheetBehavior = null;
                }
                if (customBottomSheetBehavior.getState() == 5) {
                    slideOffset = 0.0f;
                } else {
                    CustomBottomSheetBehavior customBottomSheetBehavior2 = bVar.bottomSheetBehavior;
                    if (customBottomSheetBehavior2 == null) {
                        C1346t.w("bottomSheetBehavior");
                        customBottomSheetBehavior2 = null;
                    }
                    if (customBottomSheetBehavior2.getState() == 4) {
                        slideOffset = 0.0f;
                    }
                }
                Object objEvaluate = argbEvaluator.evaluate(slideOffset, 0, Integer.valueOf(P0.a(R.color.b3_alpha50, context)));
                C1346t.d(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) objEvaluate).intValue();
                x5 x5Var2 = bVar.binding;
                if (x5Var2 == null) {
                    C1346t.w("binding");
                } else {
                    x5Var = x5Var2;
                }
                x5Var.w.setBackgroundColor(iIntValue);
            }
        }
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$j", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int b;

        j(int i) {
            this.b = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            CustomBottomSheetBehavior customBottomSheetBehavior = b.this.bottomSheetBehavior;
            x5 x5Var = null;
            if (customBottomSheetBehavior == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior = null;
            }
            customBottomSheetBehavior.h0(this.b);
            x5 x5Var2 = b.this.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var2;
            }
            x5Var.A.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            w7.d dVar = w7.d.a;
            Context contextRequireContext = b.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            dVar.k(contextRequireContext, w7.b.b);
        }
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$k", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class k implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        k(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            CustomBottomSheetBehavior customBottomSheetBehavior = b.this.bottomSheetBehavior;
            x5 x5Var = null;
            if (customBottomSheetBehavior == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior = null;
            }
            customBottomSheetBehavior.h0(this.b);
            float f = this.c;
            x5 x5Var2 = b.this.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
                x5Var2 = null;
            }
            I0.b(f, x5Var2.E);
            x5 x5Var3 = b.this.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var3;
            }
            x5Var.A.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$l", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$m", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class m implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$n", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class n implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
            view.setVisibility(8);
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$o", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class o implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$p", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class p implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
            view.setVisibility(8);
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: MainMapFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$r", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class r implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Ka.a<G> a;
        final /* synthetic */ View b;

        r(Ka.a<G> aVar, View view) {
            this.a = aVar;
            this.b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.a.invoke();
            this.b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    private final void A2() {
        ic.b bVar = new ic.b();
        this.myTabEventSubscription = bVar;
        X8.a aVar = X8.a.a;
        Tb.c cVarF = aVar.a(Y8.u.class).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: o9.z1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.B2(this.a, (Y8.u) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: o9.A1
            @Override // Xb.b
            public final void a(Object obj) {
                b.C2(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.myTabEventSubscription;
        if (bVar2 == null) {
            C1346t.w("myTabEventSubscription");
            bVar2 = null;
        }
        Tb.c cVarF2 = aVar.a(v.class).f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: o9.B1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.D2(this.a, (v) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: o9.C1
            @Override // Xb.b
            public final void a(Object obj) {
                b.E2(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B2(b bVar, Y8.u uVar) {
        X1 x1 = bVar.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        Object objU = x1.getPrimaryView();
        MyTabContentView myTabContentView = objU instanceof MyTabContentView ? (MyTabContentView) objU : null;
        if (myTabContentView != null) {
            myTabContentView.W7(p066w8.u.NONE);
        } else {
            bVar.isNeedRefreshMyTab = true;
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void B3(b bVar, p058ta.h hVar, long j2, Ka.a aVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            aVar = new Ka.a() { // from class: o9.k0
                @Override // Ka.a
                public final Object invoke() {
                    return b.C3();
                }
            };
        }
        bVar.A3(hVar, j2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C3() {
        return G.a;
    }

    private final PriorityPassMasterByCategory D1() {
        M m2 = this.realm;
        M m3 = null;
        if (m2 == null) {
            C1346t.w("realm");
            m2 = null;
        }
        PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) m2.x1(PriorityPassMasterByCategory.class).x();
        if (priorityPassMasterByCategory == null) {
            return null;
        }
        M m4 = this.realm;
        if (m4 == null) {
            C1346t.w("realm");
        } else {
            m3 = m4;
        }
        return m3.U0(priorityPassMasterByCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D2(b bVar, v vVar) {
        X1 x1 = bVar.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        Object objU = x1.getPrimaryView();
        MyTabContentView myTabContentView = objU instanceof MyTabContentView ? (MyTabContentView) objU : null;
        if (myTabContentView != null) {
            myTabContentView.W7(p066w8.u.NONE);
        } else {
            bVar.isNeedRefreshMyTab = true;
        }
        return G.a;
    }

    private final void D3(p058ta.h tab, FacilityFilterPredicator filter, List<? extends P7.e> reservations, g8.a openState) {
        p066w8.q<MainMapScreen> qVarR1 = r1();
        Ka.a<p066w8.h<MainMapScreen>> aVarX = A1().x(tab != p058ta.h.g);
        Ka.a<p066w8.h<MainMapScreen>> aVarV = A1().v();
        Ka.a<p066w8.h<MainMapScreen>> aVarZ = A1().z();
        F1 f1A1 = A1();
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        p066w8.q.g(qVarR1, new Ka.a[]{aVarX, aVarV, aVarZ, f1A1.F(tab, filter, reservations, x5Var.C.getParkDisplayed(), openState)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void E3(b bVar, p058ta.h hVar, FacilityFilterPredicator facilityFilterPredicator, List list, g8.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            hVar = ((MainMapScreen) bVar.B1().getStore().b()).getSelectedTab();
        }
        if ((i2 & 2) != 0) {
            facilityFilterPredicator = ((C0313o) bVar.v1().getStore().b()).getFilterPredicators().c(hVar);
        }
        if ((i2 & 4) != 0) {
            list = ((User) bVar.J1().getUserStore().b()).n();
        }
        if ((i2 & 8) != 0) {
            aVar = ((LocationState) bVar.z1().getStore().b()).getOpenState();
        }
        bVar.D3(hVar, facilityFilterPredicator, list, aVar);
    }

    private final void F2() {
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = B1().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: o9.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.G2(this.a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: o9.F0
            @Override // Xb.b
            public final void a(Object obj) {
                b.H2(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        long jA = T.a.a(v7.f.a.t(), 180000L);
        ic.b bVar2 = this.subscriptions;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Tb.c<Long> cVarO = Tb.c.l(jA, 180000L, timeUnit).o(Vb.a.b());
        final Ka.l lVar2 = new Ka.l() { // from class: o9.S0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.I2(this.a, (Long) obj);
            }
        };
        Tb.h hVarV2 = cVarO.v(new Xb.b() { // from class: o9.e1
            @Override // Xb.b
            public final void a(Object obj) {
                b.J2(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C1346t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF2 = B1().getStore().d.f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: o9.f1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.K2(this.a, (q) obj);
            }
        };
        Tb.h hVarV3 = cVarF2.v(new Xb.b() { // from class: o9.g1
            @Override // Xb.b
            public final void a(Object obj) {
                b.L2(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C1346t.w("subscriptions");
            bVar5 = null;
        }
        Tb.c<R> cVarF3 = B1().getStore().e.f(new C0());
        final Ka.l lVar4 = new Ka.l() { // from class: o9.h1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.M2(this.a, (List) obj);
            }
        };
        Tb.h hVarV4 = cVarF3.v(new Xb.b() { // from class: o9.i1
            @Override // Xb.b
            public final void a(Object obj) {
                b.N2(lVar4, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.subscriptions;
        if (bVar6 == null) {
            C1346t.w("subscriptions");
            bVar6 = null;
        }
        Tb.c<R> cVarF4 = B1().getStore().f.f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: o9.j1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.O2(this.a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF4.v(new Xb.b() { // from class: o9.k1
            @Override // Xb.b
            public final void a(Object obj) {
                b.P2(lVar5, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.subscriptions;
        if (bVar7 == null) {
            C1346t.w("subscriptions");
            bVar7 = null;
        }
        Tb.c<R> cVarF5 = B1().getStore().h.f(new C0());
        final Ka.l lVar6 = new Ka.l() { // from class: o9.u0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.Q2(this.a, (h) obj);
            }
        };
        Tb.h hVarV6 = cVarF5.v(new Xb.b() { // from class: o9.w0
            @Override // Xb.b
            public final void a(Object obj) {
                b.R2(lVar6, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar7, hVarV6);
        ic.b bVar8 = this.subscriptions;
        if (bVar8 == null) {
            C1346t.w("subscriptions");
            bVar8 = null;
        }
        Tb.c<R> cVarF6 = B1().getStore().g.h(200L, timeUnit).f(new C0());
        final Ka.l lVar7 = new Ka.l() { // from class: o9.x0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.S2(this.a, (TdrClusterItem) obj);
            }
        };
        Tb.h hVarV7 = cVarF6.v(new Xb.b() { // from class: o9.y0
            @Override // Xb.b
            public final void a(Object obj) {
                b.T2(lVar7, obj);
            }
        });
        C1346t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVar8, hVarV7);
        ic.b bVar9 = this.subscriptions;
        if (bVar9 == null) {
            C1346t.w("subscriptions");
            bVar9 = null;
        }
        Tb.c<R> cVarF7 = B1().getStore().i.f(new C0());
        final Ka.l lVar8 = new Ka.l() { // from class: o9.z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.U2(this.a, (N1) obj);
            }
        };
        Tb.h hVarV8 = cVarF7.v(new Xb.b() { // from class: o9.A0
            @Override // Xb.b
            public final void a(Object obj) {
                b.V2(lVar8, obj);
            }
        });
        C1346t.e(hVarV8, "subscribe(...)");
        dc.b.a(bVar9, hVarV8);
        ic.b bVar10 = this.subscriptions;
        if (bVar10 == null) {
            C1346t.w("subscriptions");
            bVar10 = null;
        }
        hc.a<B8.a<MainMapScreen>> aVar = B1().getStore().j;
        final Ka.l lVar9 = new Ka.l() { // from class: o9.B0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.W2((a) obj);
            }
        };
        Tb.c<R> cVarF8 = aVar.k(new Xb.d() { // from class: o9.C0
            @Override // Xb.d
            public final Object a(Object obj) {
                return b.X2(lVar9, obj);
            }
        }).f(new C0());
        final Ka.l lVar10 = new Ka.l() { // from class: o9.D0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.Y2(this.a, (a) obj);
            }
        };
        Tb.h hVarV9 = cVarF8.v(new Xb.b() { // from class: o9.E0
            @Override // Xb.b
            public final void a(Object obj) {
                b.b3(lVar10, obj);
            }
        });
        C1346t.e(hVarV9, "subscribe(...)");
        dc.b.a(bVar10, hVarV9);
        ic.b bVar11 = this.subscriptions;
        if (bVar11 == null) {
            C1346t.w("subscriptions");
            bVar11 = null;
        }
        hc.a<B8.a<User>> aVar2 = J1().getUserStore().g;
        final Ka.l lVar11 = new Ka.l() { // from class: o9.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.c3((a) obj);
            }
        };
        Tb.c<R> cVarF9 = aVar2.k(new Xb.d() { // from class: o9.I0
            @Override // Xb.d
            public final Object a(Object obj) {
                return b.d3(lVar11, obj);
            }
        }).f(new C0());
        final Ka.l lVar12 = new Ka.l() { // from class: o9.J0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.e3(this.a, (a) obj);
            }
        };
        Tb.h hVarV10 = cVarF9.v(new Xb.b() { // from class: o9.K0
            @Override // Xb.b
            public final void a(Object obj) {
                b.h3(lVar12, obj);
            }
        });
        C1346t.e(hVarV10, "subscribe(...)");
        dc.b.a(bVar11, hVarV10);
        ic.b bVar12 = this.subscriptions;
        if (bVar12 == null) {
            C1346t.w("subscriptions");
            bVar12 = null;
        }
        Tb.c<R> cVarF10 = J1().getUserStore().e.f(new C0());
        final Ka.l lVar13 = new Ka.l() { // from class: o9.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.i3(this.a, (List) obj);
            }
        };
        Tb.h hVarV11 = cVarF10.v(new Xb.b() { // from class: o9.M0
            @Override // Xb.b
            public final void a(Object obj) {
                b.j3(lVar13, obj);
            }
        });
        C1346t.e(hVarV11, "subscribe(...)");
        dc.b.a(bVar12, hVarV11);
        ic.b bVar13 = this.subscriptions;
        if (bVar13 == null) {
            C1346t.w("subscriptions");
            bVar13 = null;
        }
        Tb.c<R> cVarF11 = z1().getStore().c.f(new C0());
        final Ka.l lVar14 = new Ka.l() { // from class: o9.N0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.k3(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV12 = cVarF11.v(new Xb.b() { // from class: o9.O0
            @Override // Xb.b
            public final void a(Object obj) {
                b.l3(lVar14, obj);
            }
        });
        C1346t.e(hVarV12, "subscribe(...)");
        dc.b.a(bVar13, hVarV12);
        ic.b bVar14 = this.subscriptions;
        if (bVar14 == null) {
            C1346t.w("subscriptions");
            bVar14 = null;
        }
        hc.a<Boolean> aVar3 = z1().getStore().d;
        final Ka.l lVar15 = new Ka.l() { // from class: o9.P0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.m3((Boolean) obj);
            }
        };
        Tb.c<R> cVarF12 = aVar3.k(new Xb.d() { // from class: o9.Q0
            @Override // Xb.d
            public final Object a(Object obj) {
                return b.n3(lVar15, obj);
            }
        }).f(new C0());
        final Ka.l lVar16 = new Ka.l() { // from class: o9.T0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.o3(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV13 = cVarF12.v(new Xb.b() { // from class: o9.U0
            @Override // Xb.b
            public final void a(Object obj) {
                b.p3(lVar16, obj);
            }
        });
        C1346t.e(hVarV13, "subscribe(...)");
        dc.b.a(bVar14, hVarV13);
        ic.b bVar15 = this.subscriptions;
        if (bVar15 == null) {
            C1346t.w("subscriptions");
            bVar15 = null;
        }
        Tb.c<R> cVarF13 = z1().getStore().g.f(new C0());
        final Ka.l lVar17 = new Ka.l() { // from class: o9.V0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.q3(this.a, (g8.a) obj);
            }
        };
        Tb.h hVarV14 = cVarF13.v(new Xb.b() { // from class: o9.W0
            @Override // Xb.b
            public final void a(Object obj) {
                b.r3(lVar17, obj);
            }
        });
        C1346t.e(hVarV14, "subscribe(...)");
        dc.b.a(bVar15, hVarV14);
        ic.b bVar16 = this.subscriptions;
        if (bVar16 == null) {
            C1346t.w("subscriptions");
            bVar16 = null;
        }
        X8.a aVar4 = X8.a.a;
        Tb.c cVarF14 = aVar4.a(UpdateBottomSheetEvent.class).f(new C0());
        final Ka.l lVar18 = new Ka.l() { // from class: o9.X0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.s3(this.a, (UpdateBottomSheetEvent) obj);
            }
        };
        Tb.h hVarV15 = cVarF14.v(new Xb.b() { // from class: o9.Y0
            @Override // Xb.b
            public final void a(Object obj) {
                b.t3(lVar18, obj);
            }
        });
        C1346t.e(hVarV15, "subscribe(...)");
        dc.b.a(bVar16, hVarV15);
        ic.b bVar17 = this.subscriptions;
        if (bVar17 == null) {
            C1346t.w("subscriptions");
            bVar17 = null;
        }
        Tb.c cVarF15 = aVar4.a(Y8.k.class).f(new C0());
        final Ka.l lVar19 = new Ka.l() { // from class: o9.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.u3(this.a, (k) obj);
            }
        };
        Tb.h hVarV16 = cVarF15.v(new Xb.b() { // from class: o9.a1
            @Override // Xb.b
            public final void a(Object obj) {
                b.v3(lVar19, obj);
            }
        });
        C1346t.e(hVarV16, "subscribe(...)");
        dc.b.a(bVar17, hVarV16);
        ic.b bVar18 = this.subscriptions;
        if (bVar18 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar3 = bVar18;
        }
        Tb.c<R> cVarF16 = J1().getUserStore().m.f(new C0());
        final Ka.l lVar20 = new Ka.l() { // from class: o9.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.w3(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV17 = cVarF16.v(new Xb.b() { // from class: o9.d1
            @Override // Xb.b
            public final void a(Object obj) {
                b.z3(lVar20, obj);
            }
        });
        C1346t.e(hVarV17, "subscribe(...)");
        dc.b.a(bVar3, hVarV17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    public final void F3() {
        int i2;
        androidx.fragment.app.u activity = getActivity();
        if (activity == null) {
            return;
        }
        N1 displayMode = ((MainMapScreen) B1().getStore().b()).getDisplayMode();
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior = this.bottomSheetBehavior;
        if (customBottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            customBottomSheetBehavior = null;
        }
        long state = customBottomSheetBehavior.getState();
        boolean z = true;
        if (this.enableMapStatusBarRules && (i2 = c.b[displayMode.ordinal()]) != 1) {
            if (i2 == 2 || i2 == 3) {
                z = false;
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (state != 4) {
                    z = false;
                }
            }
        }
        new g0(activity.getWindow(), activity.getWindow().getDecorView()).b(z);
    }

    private final StandbyPassCategory G1() {
        M m2 = this.realm;
        M m3 = null;
        if (m2 == null) {
            C1346t.w("realm");
            m2 = null;
        }
        RealmQuery realmQueryX1 = m2.x1(StandbyPassCategory.class);
        O7.l lVar = this.contentSelectedCategory;
        StandbyPassCategory standbyPassCategory = (StandbyPassCategory) realmQueryX1.t("facilityCategoryValue", lVar != null ? lVar.b() : null).x();
        if (standbyPassCategory == null) {
            return null;
        }
        M m4 = this.realm;
        if (m4 == null) {
            C1346t.w("realm");
        } else {
            m3 = m4;
        }
        return m3.U0(standbyPassCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G2(b bVar, List list) {
        x5 x5Var = bVar.binding;
        x5 x5Var2 = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.setClusterItems(list);
        x5 x5Var3 = bVar.binding;
        if (x5Var3 == null) {
            C1346t.w("binding");
        } else {
            x5Var2 = x5Var3;
        }
        x5Var2.z.setAllClusterItems(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I2(b bVar, Long l2) {
        v7.f.a.M0(new Date().getTime());
        p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().p(), bVar.A1().r(), bVar.A1().t()}, null, null, 6, null);
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.P();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K2(b bVar, p079za.q qVar) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.setRestroomDate(qVar);
        return G.a;
    }

    private final void L1(N parkType) {
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        ViewPager tabContentViewPager = x5Var.F;
        C1346t.e(tabContentViewPager, "tabContentViewPager");
        for (Object obj : W.a(tabContentViewPager)) {
            if (obj instanceof p063v9.p) {
                ((p063v9.p) obj).Y1(parkType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void M1() {
        for (p058ta.h hVar : p058ta.h.values()) {
            x5 x5Var = this.binding;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            TabLayout.g gVarX = x5Var.G.x(hVar.ordinal());
            if (gVarX != null) {
                gVarX.p(hVar.getBackground());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M2(b bVar, List list) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.setHotels(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O2(b bVar, List list) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.setStations(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(b bVar, f0 f0Var, F f2) {
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(b bVar, f0 f0Var, F f2) {
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q2(b bVar, p058ta.h hVar) {
        C1346t.c(hVar);
        E3(bVar, hVar, null, null, null, 14, null);
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.B.v0(hVar);
        bVar.y2();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R1(b bVar, f0 f0Var, F f2) {
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S1(b bVar, f0 f0Var, F f2) {
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    public static final G S2(b bVar, TdrClusterItem tdrClusterItem) {
        x5 x5Var;
        x5 x5Var2 = bVar.binding;
        x5 x5Var3 = null;
        if (x5Var2 == null) {
            C1346t.w("binding");
            x5Var2 = null;
        }
        x5Var2.C.setSelectedItem(tdrClusterItem);
        if (tdrClusterItem != null) {
            N1 displayMode = ((MainMapScreen) bVar.B1().getStore().b()).getDisplayMode();
            N1 n1 = N1.CARD;
            if (displayMode != n1) {
                x5 x5Var4 = bVar.binding;
                if (x5Var4 == null) {
                    C1346t.w("binding");
                } else {
                    x5Var3 = x5Var4;
                }
                x5Var3.z.R(tdrClusterItem, false);
                p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().l(n1)}, null, null, 6, null);
            } else {
                x5Var = bVar.binding;
                if (x5Var == null) {
                    C1346t.w("binding");
                } else {
                    x5Var3 = x5Var;
                }
                x5Var3.z.R(tdrClusterItem, true);
            }
        } else {
            x5Var = bVar.binding;
            if (x5Var == null) {
                C1346t.w("binding");
            } else {
                x5Var3 = x5Var;
            }
            x5Var3.z.R(tdrClusterItem, true);
        }
        if (tdrClusterItem != null) {
            bVar.w1().H0();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T1(b bVar) {
        bVar.onMapInitializedListener.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U1(b bVar, TdrClusterItem it) {
        C1346t.f(it, "it");
        bVar.m2(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G U2(b bVar, N1 n1) {
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior;
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior2;
        int i2 = n1 == null ? -1 : c.b[n1.ordinal()];
        if (i2 == 1) {
            x5 x5Var = bVar.binding;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            x5Var.E.setMode(0);
            x5 x5Var2 = bVar.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
                x5Var2 = null;
            }
            x5Var2.B.z0(((MainMapScreen) bVar.B1().getStore().b()).getSelectedTab());
            int i3 = R.dimen.my_tab_height;
            Context contextRequireContext = bVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            int iC = P0.c(i3, contextRequireContext);
            int i4 = R.dimen.map_buttons_translation_y_list_mode;
            Context contextRequireContext2 = bVar.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            int iC2 = P0.c(i4, contextRequireContext2);
            x5 x5Var3 = bVar.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
                x5Var3 = null;
            }
            CoordinatorLayout listLayoutView = x5Var3.B;
            C1346t.e(listLayoutView, "listLayoutView");
            if (listLayoutView.getVisibility() == 8) {
                x5 x5Var4 = bVar.binding;
                if (x5Var4 == null) {
                    C1346t.w("binding");
                    x5Var4 = null;
                }
                CoordinatorLayout listLayoutView2 = x5Var4.B;
                C1346t.e(listLayoutView2, "listLayoutView");
                x5 x5Var5 = bVar.binding;
                if (x5Var5 == null) {
                    C1346t.w("binding");
                    x5Var5 = null;
                }
                w6.c.c mapView = x5Var5.C;
                C1346t.e(mapView, "mapView");
                q1.t(listLayoutView2, mapView);
                x5 x5Var6 = bVar.binding;
                if (x5Var6 == null) {
                    C1346t.w("binding");
                    x5Var6 = null;
                }
                x5Var6.A.getViewTreeObserver().addOnGlobalLayoutListener(bVar.new k(iC, iC2));
            } else {
                CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior3 = bVar.bottomSheetBehavior;
                if (customBottomSheetBehavior3 == null) {
                    C1346t.w("bottomSheetBehavior");
                    customBottomSheetBehavior3 = null;
                }
                if (customBottomSheetBehavior3.getPeekHeight() != 0) {
                    CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior4 = bVar.bottomSheetBehavior;
                    if (customBottomSheetBehavior4 == null) {
                        C1346t.w("bottomSheetBehavior");
                        customBottomSheetBehavior4 = null;
                    }
                    customBottomSheetBehavior4.h0(iC);
                } else {
                    iC2 += iC;
                }
                float f2 = iC2;
                x5 x5Var7 = bVar.binding;
                if (x5Var7 == null) {
                    C1346t.w("binding");
                    x5Var7 = null;
                }
                I0.b(f2, x5Var7.E);
            }
            if (((LocationState) bVar.z1().getStore().b()).getIsInPark()) {
                x5 x5Var8 = bVar.binding;
                if (x5Var8 == null) {
                    C1346t.w("binding");
                    x5Var8 = null;
                }
                ImageButton myLocation = x5Var8.D;
                C1346t.e(myLocation, "myLocation");
                if (myLocation.getVisibility() != 8) {
                    Q.e(myLocation).e(0.0f).f(0.0f).b(0.0f).h(new AnticipateOvershootInterpolator()).i(new n());
                }
            }
            x5 x5Var9 = bVar.binding;
            if (x5Var9 == null) {
                C1346t.w("binding");
                x5Var9 = null;
            }
            ViewPager cardListViewpager = x5Var9.z;
            C1346t.e(cardListViewpager, "cardListViewpager");
            I0.e(cardListViewpager, true, false, 2, null);
            p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().B(null)}, null, null, 6, null);
        } else if (i2 == 2) {
            if (((LocationState) bVar.z1().getStore().b()).getIsInPark()) {
                x5 x5Var10 = bVar.binding;
                if (x5Var10 == null) {
                    C1346t.w("binding");
                    x5Var10 = null;
                }
                ImageButton myLocation2 = x5Var10.D;
                C1346t.e(myLocation2, "myLocation");
                if (myLocation2.getVisibility() != 0) {
                    Q.e(myLocation2).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p033l9.a()).i(new m());
                }
            }
            x5 x5Var11 = bVar.binding;
            if (x5Var11 == null) {
                C1346t.w("binding");
                x5Var11 = null;
            }
            ViewPager cardListViewpager2 = x5Var11.z;
            C1346t.e(cardListViewpager2, "cardListViewpager");
            cardListViewpager2.setVisibility(0);
            x5 x5Var12 = bVar.binding;
            if (x5Var12 == null) {
                C1346t.w("binding");
                x5Var12 = null;
            }
            ViewPager cardListViewpager3 = x5Var12.z;
            C1346t.e(cardListViewpager3, "cardListViewpager");
            I0.e(cardListViewpager3, false, false, 2, null);
            x5 x5Var13 = bVar.binding;
            if (x5Var13 == null) {
                C1346t.w("binding");
                x5Var13 = null;
            }
            ImageButton imageButton = x5Var13.D;
            x5 x5Var14 = bVar.binding;
            if (x5Var14 == null) {
                C1346t.w("binding");
                x5Var14 = null;
            }
            I0.b(0.0f, imageButton, x5Var14.E);
            CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior5 = bVar.bottomSheetBehavior;
            if (customBottomSheetBehavior5 == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior = null;
            } else {
                customBottomSheetBehavior = customBottomSheetBehavior5;
            }
            customBottomSheetBehavior.h0(0);
        } else if (i2 == 3) {
            int i5 = R.dimen.map_buttons_translation_y_full_map;
            Context contextRequireContext3 = bVar.requireContext();
            C1346t.e(contextRequireContext3, "requireContext(...)");
            float fC = P0.c(i5, contextRequireContext3);
            x5 x5Var15 = bVar.binding;
            if (x5Var15 == null) {
                C1346t.w("binding");
                x5Var15 = null;
            }
            ImageButton imageButton2 = x5Var15.D;
            x5 x5Var16 = bVar.binding;
            if (x5Var16 == null) {
                C1346t.w("binding");
                x5Var16 = null;
            }
            I0.b(fC, imageButton2, x5Var16.E);
            CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior6 = bVar.bottomSheetBehavior;
            if (customBottomSheetBehavior6 == null) {
                C1346t.w("bottomSheetBehavior");
                customBottomSheetBehavior2 = null;
            } else {
                customBottomSheetBehavior2 = customBottomSheetBehavior6;
            }
            customBottomSheetBehavior2.h0(0);
            bVar.x2("full_screen");
            w7.d dVar = w7.d.a;
            Context contextRequireContext4 = bVar.requireContext();
            C1346t.e(contextRequireContext4, "requireContext(...)");
            dVar.k(contextRequireContext4, w7.b.b);
        } else if (i2 == 4) {
            x5 x5Var17 = bVar.binding;
            if (x5Var17 == null) {
                C1346t.w("binding");
                x5Var17 = null;
            }
            x5Var17.E.setMode(1);
            int i6 = R.dimen.map_mode_bottom_sheet_peek_height;
            Context contextRequireContext5 = bVar.requireContext();
            C1346t.e(contextRequireContext5, "requireContext(...)");
            int iC3 = P0.c(i6, contextRequireContext5);
            x5 x5Var18 = bVar.binding;
            if (x5Var18 == null) {
                C1346t.w("binding");
                x5Var18 = null;
            }
            w6.c.c mapView2 = x5Var18.C;
            C1346t.e(mapView2, "mapView");
            if (mapView2.getVisibility() == 8) {
                x5 x5Var19 = bVar.binding;
                if (x5Var19 == null) {
                    C1346t.w("binding");
                    x5Var19 = null;
                }
                w6.c.c mapView3 = x5Var19.C;
                C1346t.e(mapView3, "mapView");
                x5 x5Var20 = bVar.binding;
                if (x5Var20 == null) {
                    C1346t.w("binding");
                    x5Var20 = null;
                }
                CoordinatorLayout listLayoutView3 = x5Var20.B;
                C1346t.e(listLayoutView3, "listLayoutView");
                q1.u(mapView3, listLayoutView3);
                x5 x5Var21 = bVar.binding;
                if (x5Var21 == null) {
                    C1346t.w("binding");
                    x5Var21 = null;
                }
                x5Var21.A.getViewTreeObserver().addOnGlobalLayoutListener(bVar.new j(iC3));
            } else {
                CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior7 = bVar.bottomSheetBehavior;
                if (customBottomSheetBehavior7 == null) {
                    C1346t.w("bottomSheetBehavior");
                    customBottomSheetBehavior7 = null;
                }
                customBottomSheetBehavior7.h0(iC3);
            }
            if (((LocationState) bVar.z1().getStore().b()).getIsInPark()) {
                x5 x5Var22 = bVar.binding;
                if (x5Var22 == null) {
                    C1346t.w("binding");
                    x5Var22 = null;
                }
                ImageButton myLocation3 = x5Var22.D;
                C1346t.e(myLocation3, "myLocation");
                if (myLocation3.getVisibility() != 0) {
                    Q.e(myLocation3).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p033l9.a()).i(new l());
                }
            }
            x5 x5Var23 = bVar.binding;
            if (x5Var23 == null) {
                C1346t.w("binding");
                x5Var23 = null;
            }
            ImageButton imageButton3 = x5Var23.D;
            x5 x5Var24 = bVar.binding;
            if (x5Var24 == null) {
                C1346t.w("binding");
                x5Var24 = null;
            }
            I0.b(0.0f, imageButton3, x5Var24.E);
            x5 x5Var25 = bVar.binding;
            if (x5Var25 == null) {
                C1346t.w("binding");
                x5Var25 = null;
            }
            ViewPager cardListViewpager4 = x5Var25.z;
            C1346t.e(cardListViewpager4, "cardListViewpager");
            I0.e(cardListViewpager4, true, false, 2, null);
        }
        bVar.F3();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V1(b bVar) {
        bVar.l2();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W1(b bVar) {
        p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().l(N1.MAP)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean W2(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X1(b bVar) {
        p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().l(N1.LIST)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X2(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y1(b bVar) {
        N parkDisplayed;
        N1 displayMode = ((MainMapScreen) bVar.B1().getStore().b()).getDisplayMode();
        p058ta.h selectedTab = ((MainMapScreen) bVar.B1().getStore().b()).getSelectedTab();
        x5 x5Var = null;
        if (displayMode == N1.LIST) {
            x5 x5Var2 = bVar.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var2;
            }
            parkDisplayed = x5Var.B.getCurrentPark();
        } else {
            x5 x5Var3 = bVar.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var3;
            }
            parkDisplayed = x5Var.C.getParkDisplayed();
        }
        FilterActivity.Companion companion = FilterActivity.INSTANCE;
        Context contextRequireContext = bVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        bVar.startActivityForResult(companion.a(contextRequireContext, parkDisplayed, selectedTab), 1);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y2(final b bVar, final B8.a aVar) {
        p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().n()}, null, null, 6, null);
        Context context = bVar.getContext();
        if (context != null) {
            K.s(context, aVar.getError(), new Ka.a() { // from class: o9.p1
                @Override // Ka.a
                public final Object invoke() {
                    return b.a3();
                }
            }, new Ka.a() { // from class: o9.o1
                @Override // Ka.a
                public final Object invoke() {
                    return b.Z2(this.a, aVar);
                }
            }, null, null, false, 112, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z1(b bVar) {
        X1 x1 = bVar.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        KeyEvent.Callback callbackU = x1.getPrimaryView();
        if (callbackU != null && (callbackU instanceof A0)) {
            ((A0) callbackU).e();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z2(b bVar, B8.a aVar) {
        p066w8.q<MainMapScreen> qVarR1 = bVar.r1();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(qVarR1, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G a2(X1 x1, final b bVar, View view) {
        Object objU = x1.getPrimaryView();
        if (objU != null) {
            if (objU instanceof A0) {
                A0 a0 = (A0) objU;
                a0.setOnFinishRefresh(new Ka.a() { // from class: o9.u1
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.b2(this.a);
                    }
                });
                a0.setOnRetryRefresh(new Ka.a() { // from class: o9.v1
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.c2(this.a);
                    }
                });
                if (objU instanceof MyTabContentView) {
                    MyTabContentView myTabContentView = (MyTabContentView) objU;
                    myTabContentView.setOnScheduleRefreshCompletion(new Ka.l() { // from class: o9.w1
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return b.d2(this.a, (Ka.a) obj);
                        }
                    });
                    myTabContentView.setOnRefreshScreenCompleted(new Ka.l() { // from class: o9.x1
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return b.e2(this.a, (Ka.a) obj);
                        }
                    });
                }
            }
            MyTabContentView myTabContentView2 = view instanceof MyTabContentView ? (MyTabContentView) view : null;
            if (myTabContentView2 != null) {
                myTabContentView2.V7();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a3() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b2(b bVar) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.y.L();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c2(b bVar) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.y.R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c3(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d2(b bVar, Ka.a onFinish) {
        C1346t.f(onFinish, "onFinish");
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.y.P(onFinish);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean d3(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e2(b bVar, final Ka.a onFinish) {
        C1346t.f(onFinish, "onFinish");
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.y.M(new Ka.a() { // from class: o9.H1
            @Override // Ka.a
            public final Object invoke() {
                return b.f2(onFinish);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e3(final b bVar, final B8.a aVar) {
        if (C1346t.a(aVar.getErrorTag(), "error_tag_check_has_visited_ticket")) {
            p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().B()}, null, null, 6, null);
            Context context = bVar.getContext();
            if (context != null) {
                Ka.a aVar2 = new Ka.a() { // from class: o9.s1
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.f3(this.a, aVar);
                    }
                };
                Throwable error = aVar.getError();
                Ka.a aVar3 = new Ka.a() { // from class: o9.t1
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.g3();
                    }
                };
                L l2 = L.DIALOG;
                String string = bVar.getString(R.string.label_dialog_title_error);
                C1346t.e(string, "getString(...)");
                K.s(context, error, aVar3, aVar2, l2, string, false, 64, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f2(Ka.a aVar) {
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f3(b bVar, B8.a aVar) {
        p066w8.q<User> qVarI1 = bVar.I1();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(qVarI1, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, "error_tag_check_has_visited_ticket", 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G g2(b bVar, int i2) {
        int i3 = R.dimen.my_tab_height;
        Context contextRequireContext = bVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        int iC = P0.c(i3, contextRequireContext);
        int i4 = R.dimen.map_buttons_translation_y_list_mode;
        Context contextRequireContext2 = bVar.requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        int iC2 = P0.c(i4, contextRequireContext2);
        p079za.q qVar = i2 == -1 ? new p079za.q(0, Integer.valueOf(iC2 + iC)) : new p079za.q(Integer.valueOf(iC), Integer.valueOf(iC2));
        int iIntValue = ((Number) qVar.a()).intValue();
        int iIntValue2 = ((Number) qVar.b()).intValue();
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior = bVar.bottomSheetBehavior;
        x5 x5Var = null;
        if (customBottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            customBottomSheetBehavior = null;
        }
        customBottomSheetBehavior.h0(iIntValue);
        float f2 = iIntValue2;
        x5 x5Var2 = bVar.binding;
        if (x5Var2 == null) {
            C1346t.w("binding");
        } else {
            x5Var = x5Var2;
        }
        I0.b(f2, x5Var.E);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g3() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(b bVar, f0 f0Var, F f2) {
        E3(bVar, null, null, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(b bVar, f0 f0Var, F f2) {
        E3(bVar, null, null, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i3(b bVar, List list) {
        C1346t.c(list);
        E3(bVar, null, null, list, null, 11, null);
        androidx.fragment.app.u activity = bVar.getActivity();
        if (activity != null) {
            C1936n.i(activity);
        }
        androidx.fragment.app.u activity2 = bVar.getActivity();
        if (activity2 != null) {
            C1936n.h(activity2);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            P7.e eVar = (P7.e) it.next();
            androidx.fragment.app.u activity3 = bVar.getActivity();
            if (activity3 != null) {
                C1936n.B(activity3, eVar);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(b bVar, f0 f0Var, F f2) {
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k2() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k3(b bVar, Boolean bool) {
        x5 x5Var = null;
        if (!bool.booleanValue() || ((MainMapScreen) bVar.B1().getStore().b()).getDisplayMode() == N1.LIST) {
            x5 x5Var2 = bVar.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
                x5Var2 = null;
            }
            ImageButton myLocation = x5Var2.D;
            C1346t.e(myLocation, "myLocation");
            if (myLocation.getVisibility() != 8) {
                Q.e(myLocation).e(0.0f).f(0.0f).b(0.0f).h(new AnticipateOvershootInterpolator()).i(new p());
            }
        } else {
            x5 x5Var3 = bVar.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
                x5Var3 = null;
            }
            ImageButton myLocation2 = x5Var3.D;
            C1346t.e(myLocation2, "myLocation");
            if (myLocation2.getVisibility() != 0) {
                Q.e(myLocation2).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p033l9.a()).i(new o());
            }
        }
        if (bool.booleanValue()) {
            x5 x5Var4 = bVar.binding;
            if (x5Var4 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var4;
            }
            MainMapView mapView = x5Var.C;
            C1346t.e(mapView, "mapView");
            D0.i(mapView);
        } else {
            x5 x5Var5 = bVar.binding;
            if (x5Var5 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var5;
            }
            MainMapView mapView2 = x5Var.C;
            C1346t.e(mapView2, "mapView");
            D0.g(mapView2);
        }
        return G.a;
    }

    private final void l2() {
        N1 displayMode = ((MainMapScreen) B1().getStore().b()).getDisplayMode();
        N1 n1 = N1.MAP;
        if (displayMode != n1) {
            p066w8.q.g(r1(), new Ka.a[]{A1().B(null), A1().l(n1)}, null, null, 6, null);
        } else {
            p066w8.q.g(r1(), new Ka.a[]{A1().B(null), A1().l(N1.FULL_MAP)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void m2(TdrClusterItem clusterItem) {
        p066w8.q.g(r1(), new Ka.a[]{A1().B(clusterItem)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m3(Boolean bool) {
        return Boolean.valueOf(C1346t.a(bool, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(b bVar, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        p066w8.q<LocationState> qVarY1 = bVar.y1();
        C1830s1 c1830s1X1 = bVar.x1();
        CameraPosition cameraPositionE = it.e();
        C1346t.e(cameraPositionE, "getCameraPosition(...)");
        p066w8.q.g(qVarY1, new Ka.a[]{c1830s1X1.p(cameraPositionE)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n3(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o3(b bVar, Boolean bool) {
        Date date = new Date();
        v7.f fVar = v7.f.a;
        if (C1940p.d(date, fVar.q())) {
            fVar.J0(date);
            bVar.w1().z0();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p2(b bVar, ContentCardsUpdatedEvent event) {
        C1346t.f(event, "event");
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().m0(C1277e.a.v(event.getAllCards()))}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void q1() {
        this.tabScreenDelegateMap.clear();
        this.tabScreenDelegateMap.put(p058ta.h.d, C1());
        this.tabScreenDelegateMap.put(p058ta.h.e, t1());
        this.tabScreenDelegateMap.put(p058ta.h.f, s1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q2() {
        X1 x1 = this.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        KeyEvent.Callback callbackU = x1.getPrimaryView();
        if (callbackU != null) {
            boolean z = false;
            if (N1()) {
                boolean z2 = this.isNeedRefreshMyTab;
                this.isNeedRefreshMyTab = false;
                z = z2;
            }
            if (callbackU instanceof V1) {
                ((V1) callbackU).d(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q3(b bVar, g8.a aVar) {
        x5 x5Var = bVar.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.z.setOpenState(aVar);
        C1346t.c(aVar);
        E3(bVar, null, null, null, aVar, 7, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r2(b bVar) {
        EntryRequestMasterV2 entryRequestMasterV2U1 = bVar.u1();
        Context contextRequireContext = bVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        boolean z = false;
        if (entryRequestMasterV2U1 != null && entryRequestMasterV2U1.an()) {
            z = true;
        }
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.b(bVar, contextRequireContext, 1008, entryRequestMasterV2U1, !z, null, 16, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s2(b bVar) {
        bVar.I1().f(new Ka.a[]{o4.z(bVar.H1(), null, 1, null)}, p066w8.u.FULL_SCREEN, "error_tag_check_has_visited_ticket");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s3(b bVar, UpdateBottomSheetEvent updateBottomSheetEvent) {
        B3(bVar, updateBottomSheetEvent.getTab(), updateBottomSheetEvent.getState(), null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final EntryRequestMasterV2 u1() {
        M m2 = this.realm;
        M m3 = null;
        if (m2 == null) {
            C1346t.w("realm");
            m2 = null;
        }
        EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) m2.x1(EntryRequestMasterV2.class).x();
        if (entryRequestMasterV2 == null) {
            return null;
        }
        M m4 = this.realm;
        if (m4 == null) {
            C1346t.w("realm");
        } else {
            m3 = m4;
        }
        return m3.U0(entryRequestMasterV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u2() {
        X8.a.a.b(new ShowDialogEvent(M8.b.INSTANCE.a(M8.d.PREMIER_ACCESS), "CategorySelectBottomSheetDialogFragment"));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u3(b bVar, Y8.k kVar) {
        p066w8.q.g(bVar.r1(), new Ka.a[]{bVar.A1().B(null)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v2(b bVar) {
        Context contextRequireContext = bVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.i(bVar, contextRequireContext, 1035, bVar.D1(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, null, 16, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w2(O7.l lVar, b bVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarB = lVar != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(lVar) : null;
        if (bVarB == null) {
            X8.a.a.b(new ShowDialogEvent(M8.b.INSTANCE.a(M8.d.STANDBY_PASS), "CategorySelectBottomSheetDialogFragment"));
        } else {
            Context contextRequireContext = bVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.c(bVar, contextRequireContext, 1013, bVar.G1(), bVarB, null, 16, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w3(final b bVar, Boolean bool) {
        if (bool == null) {
            return G.a;
        }
        p066w8.q.g(bVar.I1(), new Ka.a[]{bVar.H1().D()}, null, null, 6, null);
        final Context contextRequireContext = bVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        if (bool.booleanValue()) {
            InterfaceC1272b0.a.e(bVar, bVar, y0.G, null, null, ta.n.c.b, 12, null);
        } else {
            Y yB = Y.INSTANCE.b(new Ka.l() { // from class: o9.q1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.x3(this.a, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: o9.r1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return b.y3(this.a, contextRequireContext, (String) obj);
                }
            });
            yB.N(bVar.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x2(String str) {
        if (C1346t.a(this.gaAction, str)) {
            return;
        }
        this.gaAction = str;
        if (str != null) {
            if (C1346t.a(str, "full_screen")) {
                w1().G0();
            } else {
                w1().D1(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x3(b bVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(bVar.getString(R.string.label_mobile_order_has_not_visited_ticket_dialog_message));
        build.d(false);
        build.c(true);
        String string = bVar.getString(R.string.label_mobile_order_ticket_scan);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    private final void y2() {
        p058ta.h selectedTab = ((MainMapScreen) B1().getStore().b()).getSelectedTab();
        FacilityFilterPredicator facilityFilterPredicatorC = ((C0313o) v1().getStore().b()).getFilterPredicators().c(selectedTab);
        int i2 = c.c[selectedTab.ordinal()];
        boolean z = false;
        if (i2 != 1 && i2 != 2) {
            List<O7.l> listB = facilityFilterPredicatorC.b();
            if (listB == null || !listB.isEmpty()) {
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    if (!facilityFilterPredicatorC.c((O7.l) it.next()).isEmpty()) {
                        z = true;
                        break;
                    }
                }
            }
        } else if (!facilityFilterPredicatorC.b().isEmpty()) {
            z = true;
            break;
        }
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.E.setValidFilter(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y3(b bVar, Context context, String it) {
        C1346t.f(it, "it");
        N parkType = ((LocationState) bVar.z1().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = N.b;
        }
        bVar.startActivityForResult(TicketQRScanActivity.INSTANCE.a(context, p058ta.f.MOBILE_ORDER, parkType, ta.n.e.b), 1039);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final F1 A1() {
        F1 f1 = this.mapActionCreator;
        if (f1 != null) {
            return f1;
        }
        C1346t.w("mapActionCreator");
        return null;
    }

    public final void A3(p058ta.h tab, long state, Ka.a<G> onPageChanged) {
        C1346t.f(tab, "tab");
        C1346t.f(onPageChanged, "onPageChanged");
        x5 x5Var = this.binding;
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        if (x5Var.F.getCurrentItem() == tab.ordinal()) {
            onPageChanged.invoke();
        } else {
            x5 x5Var2 = this.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
                x5Var2 = null;
            }
            NoSwipeViewPager tabContentViewPager = x5Var2.F;
            C1346t.e(tabContentViewPager, "tabContentViewPager");
            tabContentViewPager.c(new q(tab, this, onPageChanged));
            x5 x5Var3 = this.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
                x5Var3 = null;
            }
            x5Var3.F.setCurrentItem(tab.ordinal());
        }
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior2 = this.bottomSheetBehavior;
        if (customBottomSheetBehavior2 == null) {
            C1346t.w("bottomSheetBehavior");
        } else {
            customBottomSheetBehavior = customBottomSheetBehavior2;
        }
        customBottomSheetBehavior.i0(state);
    }

    public final MainMapStoreWrapper B1() {
        MainMapStoreWrapper mainMapStoreWrapper = this.mapStoreWrapper;
        if (mainMapStoreWrapper != null) {
            return mainMapStoreWrapper;
        }
        C1346t.w("mapStoreWrapper");
        return null;
    }

    public final p063v9.q C1() {
        p063v9.q qVar = this.playTabScreenDelegate;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("playTabScreenDelegate");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void E(Context context, int i2, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.j(this, context, i2, priorityPassMasterByCategory, bVar, fragmentManager, aVar);
    }

    public final jp.tokyodisneyresort.portalapp.ui.main.map.c E1() {
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        return x5Var.C.getRender();
    }

    public final List<com.google.android.gms.maps.model.f> F1() {
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        return x5Var.C.getRestRoomMarkers();
    }

    public final o4 H1() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i2, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i2, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    public final p066w8.q<User> I1() {
        p066w8.q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    public final UserStoreWrapper J1() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    public final void K1() {
        if (o1()) {
            p066w8.q.g(r1(), new Ka.a[]{A1().B(null), A1().l(N1.MAP)}, null, null, 6, null);
        }
    }

    public final boolean N1() {
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        return x5Var.F.getCurrentItem() == p058ta.h.c.ordinal();
    }

    public final void O1() {
        this.enableMapStatusBarRules = true;
        F3();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i2, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i2, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    @Override // p042o9.InterfaceC1457a
    public void a(O7.l facilityCategory) {
        this.contentSelectedCategory = facilityCategory;
        boolean isInPark = ((LocationState) z1().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) J1().getUserStore().b()).getLoginSession();
        p1(this, loginSession != null ? loginSession.f() : false, isInPark, 1037, R.string.label_error_priority_pass_within_park, new Ka.a() { // from class: o9.D1
            @Override // Ka.a
            public final Object invoke() {
                return b.v2(this.a);
            }
        });
    }

    @Override // p042o9.InterfaceC1457a
    public void e(final O7.l facilityCategory) {
        this.contentSelectedCategory = facilityCategory;
        boolean isInPark = ((LocationState) z1().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) J1().getUserStore().b()).getLoginSession();
        p1(this, loginSession != null ? loginSession.f() : false, isInPark, 1014, R.string.label_details_not_use_fast_pass, new Ka.a() { // from class: o9.G1
            @Override // Ka.a
            public final Object invoke() {
                return b.w2(facilityCategory, this);
            }
        });
    }

    @Override // p042o9.InterfaceC1457a
    public void g(O7.l facilityCategory) {
        this.contentSelectedCategory = facilityCategory;
        boolean isInPark = ((LocationState) z1().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) J1().getUserStore().b()).getLoginSession();
        p1(this, loginSession != null ? loginSession.f() : false, isInPark, 1020, R.string.label_error_entry_request_within_park, new Ka.a() { // from class: o9.I1
            @Override // Ka.a
            public final Object invoke() {
                return b.r2(this.a);
            }
        });
    }

    @Override // p042o9.InterfaceC1457a
    public void i(O7.l facilityCategory) {
        this.contentSelectedCategory = facilityCategory;
        boolean isInPark = ((LocationState) z1().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) J1().getUserStore().b()).getLoginSession();
        p1(this, loginSession != null ? loginSession.f() : false, isInPark, 1038, R.string.label_error_mobile_order_within_park, new Ka.a() { // from class: o9.F1
            @Override // Ka.a
            public final Object invoke() {
                return b.s2(this.a);
            }
        });
    }

    @Override // p042o9.InterfaceC1457a
    public void k(O7.l facilityCategory) {
        this.contentSelectedCategory = facilityCategory;
        boolean isInPark = ((LocationState) z1().getStore().b()).getIsInPark();
        Z7.g loginSession = ((User) J1().getUserStore().b()).getLoginSession();
        p1(this, loginSession != null ? loginSession.f() : false, isInPark, 1023, R.string.label_error_premier_access_within_park, new Ka.a() { // from class: o9.E1
            @Override // Ka.a
            public final Object invoke() {
                return b.u2();
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.b
    public void k0(Context context, int i2, PriorityPassMasterByCategory priorityPassMasterByCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.h(this, context, i2, priorityPassMasterByCategory, bVar, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void l0(Fragment fragment, y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.c(this, fragment, y0Var, str, str2, nVar);
    }

    public final boolean o1() {
        return ((MainMapScreen) B1().getStore().b()).getDisplayMode() == N1.LIST || ((MainMapScreen) B1().getStore().b()).getDisplayMode() == N1.CARD || ((MainMapScreen) B1().getStore().b()).getDisplayMode() == N1.FULL_MAP;
    }

    public final void o2() {
        B3(this, p058ta.h.c, 3L, null, 4, null);
        X1 x1 = this.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        Object objU = x1.getPrimaryView();
        MyTabContentView myTabContentView = objU instanceof MyTabContentView ? (MyTabContentView) objU : null;
        if (myTabContentView != null) {
            myTabContentView.a8();
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        this.tabContentPagerAdapter = new X1(contextRequireContext, this, this.tabScreenDelegateMap);
        x5 x5Var = this.binding;
        x5 x5Var2 = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        NoSwipeViewPager noSwipeViewPager = x5Var.F;
        X1 x1 = this.tabContentPagerAdapter;
        if (x1 == null) {
            C1346t.w("tabContentPagerAdapter");
            x1 = null;
        }
        noSwipeViewPager.setAdapter(x1);
        x5 x5Var3 = this.binding;
        if (x5Var3 == null) {
            C1346t.w("binding");
            x5Var3 = null;
        }
        x5Var3.C.f(savedInstanceState);
        for (Y1 y1 : this.tabScreenDelegateMap.values()) {
            androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
            C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            y1.k(viewLifecycleOwner);
        }
        M mC = z0.a.c();
        this.realm = mC;
        if (mC == null) {
            C1346t.w("realm");
            mC = null;
        }
        f0<UserInfoRealmObject> f0VarW = mC.x1(UserInfoRealmObject.class).w();
        f0VarW.g(new io.realm.G() { // from class: o9.G0
            public final void a(Object obj, F f2) {
                b.h2(this.a, (f0) obj, f2);
            }
        });
        this.userInfoRealmObjectRealmResult = f0VarW;
        M m2 = this.realm;
        if (m2 == null) {
            C1346t.w("realm");
            m2 = null;
        }
        f0<FacilitiesResponseV4> f0VarW2 = m2.x1(FacilitiesResponseV4.class).w();
        f0VarW2.g(new io.realm.G() { // from class: o9.L1
            public final void a(Object obj, F f2) {
                b.i2(this.a, (f0) obj, f2);
            }
        });
        this.facilitiesRealmResult = f0VarW2;
        M m3 = this.realm;
        if (m3 == null) {
            C1346t.w("realm");
            m3 = null;
        }
        f0<ReservationHistoriesResponseV2> f0VarW3 = m3.x1(ReservationHistoriesResponseV2.class).w();
        f0VarW3.g(new io.realm.G() { // from class: o9.l0
            public final void a(Object obj, F f2) {
                b.j2(this.a, (f0) obj, f2);
            }
        });
        this.reservationsRealmResult = f0VarW3;
        M m4 = this.realm;
        if (m4 == null) {
            C1346t.w("realm");
            m4 = null;
        }
        f0<EntryRequestOfferHistoryV2> f0VarW4 = m4.x1(EntryRequestOfferHistoryV2.class).w();
        f0VarW4.g(new io.realm.G() { // from class: o9.m0
            public final void a(Object obj, F f2) {
                b.P1(this.a, (f0) obj, f2);
            }
        });
        this.entryRequestOfferRealmResult = f0VarW4;
        M m5 = this.realm;
        if (m5 == null) {
            C1346t.w("realm");
            m5 = null;
        }
        f0<FastPassStandardV2> f0VarW5 = m5.x1(FastPassStandardV2.class).w();
        f0VarW5.g(new io.realm.G() { // from class: o9.n0
            public final void a(Object obj, F f2) {
                b.Q1(this.a, (f0) obj, f2);
            }
        });
        this.fastPassStandardRealmResult = f0VarW5;
        M m6 = this.realm;
        if (m6 == null) {
            C1346t.w("realm");
            m6 = null;
        }
        f0<FastPassNonStandardV3> f0VarW6 = m6.x1(FastPassNonStandardV3.class).w();
        f0VarW6.g(new io.realm.G() { // from class: o9.o0
            public final void a(Object obj, F f2) {
                b.R1(this.a, (f0) obj, f2);
            }
        });
        this.fastPassNonStandardRealmResult = f0VarW6;
        M m7 = this.realm;
        if (m7 == null) {
            C1346t.w("realm");
            m7 = null;
        }
        f0<MobileOrderOrderInfo> f0VarW7 = m7.x1(MobileOrderOrderInfo.class).w();
        f0VarW7.g(new io.realm.G() { // from class: o9.p0
            public final void a(Object obj, F f2) {
                b.S1(this.a, (f0) obj, f2);
            }
        });
        this.moblieOrderOrderInfoRealmResult = f0VarW7;
        x5 x5Var4 = this.binding;
        if (x5Var4 == null) {
            C1346t.w("binding");
            x5Var4 = null;
        }
        TabLayout tabLayout = x5Var4.G;
        x5 x5Var5 = this.binding;
        if (x5Var5 == null) {
            C1346t.w("binding");
            x5Var5 = null;
        }
        tabLayout.setupWithViewPager(x5Var5.F);
        M1();
        x5 x5Var6 = this.binding;
        if (x5Var6 == null) {
            C1346t.w("binding");
            x5Var6 = null;
        }
        NoSwipeViewPager tabContentViewPager = x5Var6.F;
        C1346t.e(tabContentViewPager, "tabContentViewPager");
        tabContentViewPager.c(new e());
        x5 x5Var7 = this.binding;
        if (x5Var7 == null) {
            C1346t.w("binding");
            x5Var7 = null;
        }
        MainMapView mainMapView = x5Var7.C;
        mainMapView.setOnMapInitializedListener(new Ka.a() { // from class: o9.q0
            @Override // Ka.a
            public final Object invoke() {
                return b.T1(this.a);
            }
        });
        mainMapView.setOnClusterItemFocusListener(new Ka.l() { // from class: o9.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.U1(this.a, (TdrClusterItem) obj);
            }
        });
        mainMapView.setOnClusterItemFocusClearListener(new Ka.a() { // from class: o9.s0
            @Override // Ka.a
            public final Object invoke() {
                return b.V1(this.a);
            }
        });
        x5 x5Var8 = this.binding;
        if (x5Var8 == null) {
            C1346t.w("binding");
            x5Var8 = null;
        }
        x5Var8.z.setParkFilterEnabled(true);
        x5 x5Var9 = this.binding;
        if (x5Var9 == null) {
            C1346t.w("binding");
            x5Var9 = null;
        }
        FacilityCardListViewPager cardListViewpager = x5Var9.z;
        C1346t.e(cardListViewpager, "cardListViewpager");
        cardListViewpager.c(new f());
        x5 x5Var10 = this.binding;
        if (x5Var10 == null) {
            C1346t.w("binding");
            x5Var10 = null;
        }
        ImageButton myLocation = x5Var10.D;
        C1346t.e(myLocation, "myLocation");
        myLocation.setOnClickListener(new g(myLocation, this));
        x5 x5Var11 = this.binding;
        if (x5Var11 == null) {
            C1346t.w("binding");
            x5Var11 = null;
        }
        ModeSwitchView modeSwitchView = x5Var11.E;
        modeSwitchView.setOnClickMapIconListener(new Ka.a() { // from class: o9.R0
            @Override // Ka.a
            public final Object invoke() {
                return b.W1(this.a);
            }
        });
        modeSwitchView.setOnClickListIconListener(new Ka.a() { // from class: o9.c1
            @Override // Ka.a
            public final Object invoke() {
                return b.X1(this.a);
            }
        });
        modeSwitchView.setOnClickFilterListener(new Ka.a() { // from class: o9.n1
            @Override // Ka.a
            public final Object invoke() {
                return b.Y1(this.a);
            }
        });
        x5 x5Var12 = this.binding;
        if (x5Var12 == null) {
            C1346t.w("binding");
            x5Var12 = null;
        }
        x5Var12.y.setOnRequireRefresh(new Ka.a() { // from class: o9.y1
            @Override // Ka.a
            public final Object invoke() {
                return b.Z1(this.a);
            }
        });
        final X1 x2 = this.tabContentPagerAdapter;
        if (x2 == null) {
            C1346t.w("tabContentPagerAdapter");
            x2 = null;
        }
        x2.w(new Ka.l() { // from class: o9.J1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.a2(x2, this, (View) obj);
            }
        });
        x5 x5Var13 = this.binding;
        if (x5Var13 == null) {
            C1346t.w("binding");
            x5Var13 = null;
        }
        View background = x5Var13.w;
        C1346t.e(background, "background");
        background.setOnClickListener(new d());
        x5 x5Var14 = this.binding;
        if (x5Var14 == null) {
            C1346t.w("binding");
            x5Var14 = null;
        }
        x5Var14.A.getViewTreeObserver().addOnGlobalLayoutListener(new h());
        CustomBottomSheetBehavior.Companion companion = CustomBottomSheetBehavior.INSTANCE;
        x5 x5Var15 = this.binding;
        if (x5Var15 == null) {
            C1346t.w("binding");
            x5Var15 = null;
        }
        FrameLayout bottomSheet = x5Var15.x;
        C1346t.e(bottomSheet, "bottomSheet");
        this.bottomSheetBehavior = companion.a(bottomSheet);
        ReloadButtonBehavior.Companion companion2 = ReloadButtonBehavior.INSTANCE;
        x5 x5Var16 = this.binding;
        if (x5Var16 == null) {
            C1346t.w("binding");
            x5Var16 = null;
        }
        ReloadButton buttonReload = x5Var16.y;
        C1346t.e(buttonReload, "buttonReload");
        this.reloadButtonBehavior = companion2.a(buttonReload);
        CustomBottomSheetBehavior<FrameLayout> customBottomSheetBehavior = this.bottomSheetBehavior;
        if (customBottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            customBottomSheetBehavior = null;
        }
        customBottomSheetBehavior.a0(new i());
        x5 x5Var17 = this.binding;
        if (x5Var17 == null) {
            C1346t.w("binding");
            x5Var17 = null;
        }
        x5Var17.B.getScrollOutTabBehavior().V(new Ka.l() { // from class: o9.K1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.g2(this.a, ((Integer) obj).intValue());
            }
        });
        androidx.lifecycle.h lifecycle = getLifecycle();
        x5 x5Var18 = this.binding;
        if (x5Var18 == null) {
            C1346t.w("binding");
        } else {
            x5Var2 = x5Var18;
        }
        ListModeView listLayoutView = x5Var2.B;
        C1346t.e(listLayoutView, "listLayoutView");
        lifecycle.a(listLayoutView);
        p066w8.q.g(r1(), new Ka.a[]{A1().r()}, null, null, 6, null);
        p066w8.q.g(I1(), new Ka.a[]{H1().Y()}, null, null, 6, null);
        A2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        androidx.fragment.app.u activity;
        FragmentManager supportFragmentManager3;
        FragmentManager supportFragmentManager4;
        FragmentManager supportFragmentManager5;
        androidx.fragment.app.u activity2;
        FragmentManager supportFragmentManager6;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1 && ((MainMapScreen) B1().getStore().b()).getDisplayMode() == N1.CARD) {
                K1();
                return;
            }
            return;
        }
        if (requestCode == 1014) {
            if (resultCode == -1) {
                if (!((LocationState) z1().getStore().b()).getIsInPark()) {
                    androidx.fragment.app.u activity3 = getActivity();
                    if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                        return;
                    }
                    Y.Companion companion = Y.INSTANCE;
                    String string = getString(R.string.label_details_not_use_fast_pass);
                    C1346t.e(string, "getString(...)");
                    companion.d(string).N(supportFragmentManager, "OlcBlurDialogFragment");
                    return;
                }
                O7.l lVar = this.contentSelectedCategory;
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarB = lVar != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(lVar) : null;
                androidx.fragment.app.u activity4 = getActivity();
                if (activity4 == null || (supportFragmentManager2 = activity4.getSupportFragmentManager()) == null) {
                    return;
                }
                if (bVarB == 0) {
                    M8.b.INSTANCE.a(M8.d.STANDBY_PASS).N(supportFragmentManager2, "CategorySelectBottomSheetDialogFragment");
                    return;
                }
                Context contextRequireContext = requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.e(this, contextRequireContext, 1013, G1(), supportFragmentManager2, bVarB, null, null, 96, null);
                return;
            }
            return;
        }
        if (requestCode == 1020) {
            if (resultCode != -1 || (activity = getActivity()) == null || (supportFragmentManager3 = activity.getSupportFragmentManager()) == null) {
                return;
            }
            if (!((LocationState) z1().getStore().b()).getIsInPark()) {
                Y.Companion companion2 = Y.INSTANCE;
                String string2 = getString(R.string.label_error_entry_request_within_park);
                C1346t.e(string2, "getString(...)");
                companion2.d(string2).N(supportFragmentManager3, "OlcBlurDialogFragment");
                return;
            }
            EntryRequestMasterV2 entryRequestMasterV2U1 = u1();
            boolean z = false;
            Context contextRequireContext2 = requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            if (entryRequestMasterV2U1 != null && entryRequestMasterV2U1.an()) {
                z = true;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.d(this, contextRequireContext2, 1008, entryRequestMasterV2U1, true ^ z, supportFragmentManager3, null, 32, null);
            return;
        }
        if (requestCode == 1023) {
            if (resultCode == -1) {
                if (((LocationState) z1().getStore().b()).getIsInPark()) {
                    androidx.fragment.app.u activity5 = getActivity();
                    if (activity5 == null || (supportFragmentManager5 = activity5.getSupportFragmentManager()) == null) {
                        return;
                    }
                    M8.b.INSTANCE.a(M8.d.PREMIER_ACCESS).N(supportFragmentManager5, "CategorySelectBottomSheetDialogFragment");
                    return;
                }
                androidx.fragment.app.u activity6 = getActivity();
                if (activity6 == null || (supportFragmentManager4 = activity6.getSupportFragmentManager()) == null) {
                    return;
                }
                Y.Companion companion3 = Y.INSTANCE;
                String string3 = getString(R.string.label_error_premier_access_within_park);
                C1346t.e(string3, "getString(...)");
                companion3.d(string3).N(supportFragmentManager4, "OlcBlurDialogFragment");
                return;
            }
            return;
        }
        switch (requestCode) {
            case 1037:
                if (resultCode == -1 && (activity2 = getActivity()) != null && (supportFragmentManager6 = activity2.getSupportFragmentManager()) != null) {
                    if (!((LocationState) z1().getStore().b()).getIsInPark()) {
                        Y.Companion companion4 = Y.INSTANCE;
                        String string4 = getString(R.string.label_error_priority_pass_within_park);
                        C1346t.e(string4, "getString(...)");
                        companion4.d(string4).N(supportFragmentManager6, "OlcBlurDialogFragment");
                    } else {
                        Context contextRequireContext3 = requireContext();
                        C1346t.e(contextRequireContext3, "requireContext(...)");
                        jp.tokyodisneyresort.portalapp.ui.prioritypass.b.a.k(this, contextRequireContext3, 1035, D1(), jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g, supportFragmentManager6, null, 32, null);
                    }
                    break;
                }
                break;
            case 1038:
                if (resultCode == -1) {
                    if (!((LocationState) z1().getStore().b()).getIsInPark()) {
                        Y.Companion companion5 = Y.INSTANCE;
                        String string5 = getString(R.string.label_error_mobile_order_within_park);
                        C1346t.e(string5, "getString(...)");
                        companion5.d(string5).N(getChildFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        I1().f(new Ka.a[]{o4.z(H1(), null, 1, null)}, p066w8.u.FULL_SCREEN, "error_tag_check_has_visited_ticket");
                    }
                }
                break;
            case 1039:
                if ((data != null ? data.getStringExtra("key_scanned_ticket_no") : null) != null) {
                    InterfaceC1272b0.a.e(this, this, y0.G, null, null, ta.n.c.b, 12, null);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        y7.a.a.a(context).q(new C2(this)).a(this);
        q1();
        if (context instanceof InterfaceC0120b) {
            this.onChangeTabListener = (InterfaceC0120b) context;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBinding = (x5) androidx.databinding.f.e(inflater, R.layout.fragment_main_map, container, false);
        this.binding = viewDataBinding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    public void onDestroy() {
        androidx.lifecycle.h lifecycle = getLifecycle();
        x5 x5Var = this.binding;
        ic.b bVar = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        ListModeView listLayoutView = x5Var.B;
        C1346t.e(listLayoutView, "listLayoutView");
        lifecycle.c(listLayoutView);
        x5 x5Var2 = this.binding;
        if (x5Var2 == null) {
            C1346t.w("binding");
            x5Var2 = null;
        }
        x5Var2.C.g();
        f0<ReservationHistoriesResponseV2> f0Var = this.reservationsRealmResult;
        if (f0Var == null) {
            C1346t.w("reservationsRealmResult");
            f0Var = null;
        }
        f0Var.k();
        f0<EntryRequestOfferHistoryV2> f0Var2 = this.entryRequestOfferRealmResult;
        if (f0Var2 == null) {
            C1346t.w("entryRequestOfferRealmResult");
            f0Var2 = null;
        }
        f0Var2.k();
        f0<FacilitiesResponseV4> f0Var3 = this.facilitiesRealmResult;
        if (f0Var3 == null) {
            C1346t.w("facilitiesRealmResult");
            f0Var3 = null;
        }
        f0Var3.k();
        M m2 = this.realm;
        if (m2 == null) {
            C1346t.w("realm");
            m2 = null;
        }
        m2.close();
        ic.b bVar2 = this.myTabEventSubscription;
        if (bVar2 == null) {
            C1346t.w("myTabEventSubscription");
        } else {
            bVar = bVar2;
        }
        bVar.d();
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        C1277e c1277e = C1277e.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        c1277e.w(contextRequireContext);
    }

    public void onLowMemory() {
        super.onLowMemory();
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.h();
    }

    public void onPause() {
        super.onPause();
        x5 x5Var = this.binding;
        x5 x5Var2 = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.i();
        x5 x5Var3 = this.binding;
        if (x5Var3 == null) {
            C1346t.w("binding");
        } else {
            x5Var2 = x5Var3;
        }
        x5Var2.C.e(new com.google.android.gms.maps.f() { // from class: o9.v0
            public final void d(c cVar) {
                b.n2(this.a, cVar);
            }
        });
    }

    public void onResume() {
        super.onResume();
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.j();
        F3();
    }

    public void onSaveInstanceState(Bundle outState) {
        C1346t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        x5 x5Var = this.binding;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.k(outState);
    }

    public void onStart() {
        super.onStart();
        x5 x5Var = this.binding;
        x5 x5Var2 = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.l();
        x5 x5Var3 = this.binding;
        if (x5Var3 == null) {
            C1346t.w("binding");
        } else {
            x5Var2 = x5Var3;
        }
        x5Var2.C.Q();
        F2();
        Iterator<T> it = this.tabScreenDelegateMap.values().iterator();
        while (it.hasNext()) {
            ((Y1) it.next()).c();
        }
    }

    public void onStop() {
        super.onStop();
        x5 x5Var = this.binding;
        ic.b bVar = null;
        if (x5Var == null) {
            C1346t.w("binding");
            x5Var = null;
        }
        x5Var.C.m();
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar = bVar2;
        }
        bVar.d();
        Iterator<T> it = this.tabScreenDelegateMap.values().iterator();
        while (it.hasNext()) {
            ((Y1) it.next()).j();
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C1277e c1277e = C1277e.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        c1277e.q(contextRequireContext, new Ka.l() { // from class: o9.l1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.p2(this.a, (ContentCardsUpdatedEvent) obj);
            }
        });
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        c1277e.k(contextRequireContext2);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void p(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i2, entryRequestMasterV2, z, fragmentManager, aVar);
    }

    public void p1(Object obj, boolean z, boolean z2, int i2, int i3, Ka.a<G> aVar) {
        InterfaceC1291m.b.a(this, obj, z, z2, i2, i3, aVar);
    }

    public final p066w8.q<MainMapScreen> r1() {
        p066w8.q<MainMapScreen> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final u s1() {
        u uVar = this.buyTabScreenDelegate;
        if (uVar != null) {
            return uVar;
        }
        C1346t.w("buyTabScreenDelegate");
        return null;
    }

    public final p048q9.q t1() {
        p048q9.q qVar = this.eatTabScreenDelegate;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("eatTabScreenDelegate");
        return null;
    }

    public final void t2(N parkType) {
        C1346t.f(parkType, "parkType");
        int i2 = c.a[parkType.ordinal()];
        x5 x5Var = null;
        if (i2 == 1) {
            x5 x5Var2 = this.binding;
            if (x5Var2 == null) {
                C1346t.w("binding");
                x5Var2 = null;
            }
            MainMapView mainMapView = x5Var2.C;
            N n2 = N.b;
            mainMapView.V(n2);
            x5 x5Var3 = this.binding;
            if (x5Var3 == null) {
                C1346t.w("binding");
            } else {
                x5Var = x5Var3;
            }
            x5Var.B.x0(n2);
            L1(n2);
            return;
        }
        if (i2 != 2) {
            return;
        }
        x5 x5Var4 = this.binding;
        if (x5Var4 == null) {
            C1346t.w("binding");
            x5Var4 = null;
        }
        MainMapView mainMapView2 = x5Var4.C;
        N n3 = N.c;
        mainMapView2.V(n3);
        x5 x5Var5 = this.binding;
        if (x5Var5 == null) {
            C1346t.w("binding");
        } else {
            x5Var = x5Var5;
        }
        x5Var.B.x0(n3);
        L1(n3);
    }

    public final FilterStoreWrapper v1() {
        FilterStoreWrapper filterStoreWrapper = this.filterStoreWrapper;
        if (filterStoreWrapper != null) {
            return filterStoreWrapper;
        }
        C1346t.w("filterStoreWrapper");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i2, entryRequestMasterV2, z, aVar);
    }

    public final U w1() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1830s1 x1() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final p066w8.q<LocationState> y1() {
        p066w8.q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i2, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i2, standbyPassCategory, bVar, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void z0(Activity activity, y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.a(this, activity, y0Var, str, str2, nVar);
    }

    public final LocationStoreWrapper z1() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final void z2(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onMapInitializedListener = aVar;
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$e", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements ViewPager.j {
        public e() {
        }

        public void f(int position) {
            x5 x5Var = b.this.binding;
            ReloadButtonBehavior reloadButtonBehavior = null;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            x5Var.y.L();
            ReloadButtonBehavior reloadButtonBehavior2 = b.this.reloadButtonBehavior;
            if (reloadButtonBehavior2 == null) {
                C1346t.w("reloadButtonBehavior");
            } else {
                reloadButtonBehavior = reloadButtonBehavior2;
            }
            reloadButtonBehavior.L();
            p066w8.q.g(b.this.r1(), new Ka.a[]{b.this.A1().D(p058ta.h.values()[position])}, null, null, 6, null);
            InterfaceC0120b interfaceC0120b = b.this.onChangeTabListener;
            if (interfaceC0120b != null) {
                interfaceC0120b.F();
            }
            b.this.q2();
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$f", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements ViewPager.j {
        public f() {
        }

        public void f(int position) {
            p066w8.q<MainMapScreen> qVarR1 = b.this.r1();
            F1 f1A1 = b.this.A1();
            x5 x5Var = b.this.binding;
            if (x5Var == null) {
                C1346t.w("binding");
                x5Var = null;
            }
            p066w8.q.g(qVarR1, new Ka.a[]{f1A1.B(x5Var.z.getClusterItems().get(position))}, null, null, 6, null);
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/b$q", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class q implements ViewPager.j {
        final /* synthetic */ p058ta.h a;
        final /* synthetic */ b b;
        final /* synthetic */ Ka.a c;

        public q(p058ta.h hVar, b bVar, Ka.a aVar) {
            this.a = hVar;
            this.b = bVar;
            this.c = aVar;
        }

        public void f(int position) {
            ViewTreeObserver viewTreeObserver;
            if (position == this.a.ordinal()) {
                x5 x5Var = this.b.binding;
                x5 x5Var2 = null;
                if (x5Var == null) {
                    C1346t.w("binding");
                    x5Var = null;
                }
                x5Var.F.I(this);
                x5 x5Var3 = this.b.binding;
                if (x5Var3 == null) {
                    C1346t.w("binding");
                } else {
                    x5Var2 = x5Var3;
                }
                NoSwipeViewPager tabContentViewPager = x5Var2.F;
                C1346t.e(tabContentViewPager, "tabContentViewPager");
                View viewA = s1.a(tabContentViewPager);
                if (viewA == null || (viewTreeObserver = viewA.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.addOnGlobalLayoutListener(new r(this.c, viewA));
            }
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
