package jp.tokyodisneyresort.portalapp.ui.main.my;

import D8.LocationState;
import D8.MyTabContent;
import D8.User;
import P9.PhotoPendingPurchaseData;
import U7.C1911O0;
import U7.C1925g1;
import U7.C1936n;
import U7.C1940p;
import U7.C1946s;
import U7.C1959z;
import U7.EnumC1956x;
import Y8.ActivityReenterEvent;
import Y8.ActivityResultEvent;
import Y8.C0578d;
import Y8.C0581g;
import Y8.DeepLinkStartServiceResultEvent;
import Y8.ExperienceShareGroupInvitedManuallyEvent;
import Y8.ExperienceShareGroupInvitedManuallyRefreshCompleteEvent;
import Y8.LoadingDialogEvent;
import Y8.ShowBeforeLoginDialogEvent;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import Y8.ShowToastEvent;
import Y8.UpdateBottomSheetEvent;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.android.billingclient.api.Purchase;
import com.braze.models.cards.Card;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import jp.tokyodisneyresort.portalapp.ui.reservationdetails.ReservationDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.C0684x;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p066w8.RequestStatus;
import p070x8.NoticeSmartKeyData;

/* JADX INFO: compiled from: MyTabContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\n*\u0002Ï\u0001\u0018\u0000 Ö\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002×\u0001B/\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J5\u0010+\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\u00142\u001a\b\u0002\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'0\u0013H\u0002¢\u0006\u0004\b+\u0010,J;\u00101\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u00142\b\u0010.\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0014H\u0002¢\u0006\u0004\b4\u00105JU\u0010:\u001a\u00020\u001620\b\u0002\u00108\u001a*\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'06j\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'`72\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u00109\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0016H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b>\u0010%J/\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020\u0016H\u0014¢\u0006\u0004\bG\u0010=J\u000f\u0010H\u001a\u00020\u0016H\u0014¢\u0006\u0004\bH\u0010=J\u000f\u0010I\u001a\u00020\u0016H\u0007¢\u0006\u0004\bI\u0010=J\u000f\u0010J\u001a\u00020\u0016H\u0007¢\u0006\u0004\bJ\u0010=J\u000f\u0010K\u001a\u00020\u0016H\u0007¢\u0006\u0004\bK\u0010=J\u000f\u0010L\u001a\u00020\u0016H\u0007¢\u0006\u0004\bL\u0010=J\r\u0010M\u001a\u00020\u0016¢\u0006\u0004\bM\u0010=J\r\u0010N\u001a\u00020\u0016¢\u0006\u0004\bN\u0010=J\u000f\u0010O\u001a\u00020\u0016H\u0016¢\u0006\u0004\bO\u0010=J\u0015\u0010P\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u001dH\u0016¢\u0006\u0004\bS\u0010%R(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00160'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00160'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010W\"\u0004\b]\u0010YR6\u0010f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160'\u0012\u0004\u0012\u00020\u0016\u0018\u00010_8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR6\u0010j\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160'\u0012\u0004\u0012\u00020\u0016\u0018\u00010_8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR(\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00160'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010U\u001a\u0004\bl\u0010W\"\u0004\bm\u0010YR(\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010U\u001a\u0004\bp\u0010W\"\u0004\bq\u0010YR(\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00160'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010U\u001a\u0004\bt\u0010W\"\u0004\bu\u0010YR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010|R*\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R7\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u0012\u0005\b\u0097\u0001\u0010=\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010 \u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¨\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R8\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bª\u0001\u0010\u0092\u0001\u0012\u0005\b\u00ad\u0001\u0010=\u001a\u0006\b«\u0001\u0010\u0094\u0001\"\u0006\b¬\u0001\u0010\u0096\u0001R*\u0010¶\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R*\u0010¾\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R\u001a\u0010Â\u0001\u001a\u00030¿\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010Ê\u0001\u001a\u00030Ç\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001a\u0010Î\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Õ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001¨\u0006Ø\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/MyTabContentView;", "Landroidx/recyclerview/widget/RecyclerView;", "Ljp/tokyodisneyresort/portalapp/utils/A0;", "Lo9/V1;", "Landroidx/lifecycle/l;", "Lk9/b;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lo9/a;", "contentSelectListener", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILo9/a;)V", "Ljava/util/Date;", "useDate", "", "", "encryptTicketNos", "Lza/G;", "v8", "(Ljava/util/Date;Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfos", "i8", "(Ljava/util/List;)V", "", "isLoggedIn", "Lw8/u;", "displayType", "r5", "(ZLw8/u;)V", "shouldScroll", "s5", "(Z)V", "receiptNo", "Lkotlin/Function0;", "Lw8/h;", "LD8/A;", "preActions", "t8", "(Ljava/lang/String;Ljava/util/List;)V", "entitlementId", "nextSelectionTime", "requestCode", "isVisibleTitle", "r8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "message", "c8", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "actions", "errorTag", "Y7", "(Ljava/util/ArrayList;Lw8/u;Ljava/lang/String;)V", "p5", "()V", "q8", "title", "e8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/content/Intent;", "data", "u5", "(Landroid/content/Intent;)V", "t5", "onAttachedToWindow", "onDetachedFromWindow", "onCreate", "onResume", "onStop", "onDestroy", "a8", "V7", "e", "W7", "(Lw8/u;)V", "isNeedsForceRefresh", "d", "h1", "LKa/a;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "i1", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "Lkotlin/Function1;", "j1", "LKa/l;", "getOnScheduleRefreshCompletion", "()LKa/l;", "setOnScheduleRefreshCompletion", "(LKa/l;)V", "onScheduleRefreshCompletion", "k1", "getOnRefreshScreenCompleted", "setOnRefreshScreenCompleted", "onRefreshScreenCompleted", "l1", "getCallbackRequestBluetooth", "setCallbackRequestBluetooth", "callbackRequestBluetooth", "m1", "getRequestBluetoothPermissions", "setRequestBluetoothPermissions", "requestBluetoothPermissions", "n1", "getCallbackNoUseBluetooth", "setCallbackNoUseBluetooth", "callbackNoUseBluetooth", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i0;", "o1", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i0;", "myAdapter", "p1", "Z", "isSelectedUserAvatar", "q1", "isRefreshing", "Lx8/N2;", "r1", "Lx8/N2;", "getActionCreator", "()Lx8/N2;", "setActionCreator", "(Lx8/N2;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "s1", "Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;)V", "storeWrapper", "Lw8/q;", "t1", "Lw8/q;", "getAsyncDispatcher", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lx8/o4;", "u1", "Lx8/o4;", "getUserActions", "()Lx8/o4;", "setUserActions", "(Lx8/o4;)V", "userActions", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "v1", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "getUserStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "LD8/O;", "w1", "getUserAsyncDispatcher", "setUserAsyncDispatcher", "getUserAsyncDispatcher$annotations", "userAsyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "x1", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Lw7/U;", "y1", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lic/b;", "z1", "Lic/b;", "compositeSubscription", "Lcom/android/billingclient/api/b;", "A1", "Lcom/android/billingclient/api/b;", "billingClient", "Landroid/os/Handler;", "B1", "Landroid/os/Handler;", "billingServiceReconnectHandler", "", "C1", "J", "reconnectMilliseconds", "jp/tokyodisneyresort/portalapp/ui/main/my/MyTabContentView$c", "D1", "Ljp/tokyodisneyresort/portalapp/ui/main/my/MyTabContentView$c;", "billingClientStateListener", "E1", "Ljava/lang/String;", "latestPurchaseToken", "F1", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MyTabContentView extends RecyclerView implements jp.tokyodisneyresort.portalapp.utils.A0, p042o9.V1, androidx.lifecycle.l, p029k9.b, InterfaceC1272b0 {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    private com.android.billingclient.api.b billingClient;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    private Handler billingServiceReconnectHandler;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    private long reconnectMilliseconds;

    /* JADX INFO: renamed from: D1, reason: from kotlin metadata */
    private final c billingClientStateListener;

    /* JADX INFO: renamed from: E1, reason: from kotlin metadata */
    private String latestPurchaseToken;

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private Ka.a<p079za.G> onFinishRefresh;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private Ka.a<p079za.G> onRetryRefresh;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    private Ka.l<? super Ka.a<p079za.G>, p079za.G> onScheduleRefreshCompletion;

    /* JADX INFO: renamed from: k1, reason: from kotlin metadata */
    private Ka.l<? super Ka.a<p079za.G>, p079za.G> onRefreshScreenCompleted;

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    private Ka.a<p079za.G> callbackRequestBluetooth;

    /* JADX INFO: renamed from: m1, reason: from kotlin metadata */
    private Ka.a<p079za.G> requestBluetoothPermissions;

    /* JADX INFO: renamed from: n1, reason: from kotlin metadata */
    private Ka.a<p079za.G> callbackNoUseBluetooth;

    /* JADX INFO: renamed from: o1, reason: from kotlin metadata */
    private C1179i0 myAdapter;

    /* JADX INFO: renamed from: p1, reason: from kotlin metadata */
    private boolean isSelectedUserAvatar;

    /* JADX INFO: renamed from: q1, reason: from kotlin metadata */
    private boolean isRefreshing;

    /* JADX INFO: renamed from: r1, reason: from kotlin metadata */
    @o7.a
    public p070x8.N2 actionCreator;

    /* JADX INFO: renamed from: s1, reason: from kotlin metadata */
    @o7.a
    public MyTabContentStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: t1, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<MyTabContent> asyncDispatcher;

    /* JADX INFO: renamed from: u1, reason: from kotlin metadata */
    @o7.a
    public p070x8.o4 userActions;

    /* JADX INFO: renamed from: v1, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: w1, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<User> userAsyncDispatcher;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: renamed from: z1, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: compiled from: MyTabContentView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[O7.A0.values().length];
            try {
                iArr[O7.A0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.A0.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.A0.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[O7.J0.values().length];
            try {
                iArr2[O7.J0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[O7.J0.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[O7.J0.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[b8.h.values().length];
            try {
                iArr3[b8.h.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[b8.h.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
            int[] iArr4 = new int[M8.d.values().length];
            try {
                iArr4[M8.d.PRIORITY_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[M8.d.STANDBY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[M8.d.PREMIER_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: compiled from: MyTabContentView.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/MyTabContentView$c", "Lcom/android/billingclient/api/d;", "Lza/G;", "d", "()V", "Lcom/android/billingclient/api/g;", "billingResult", "a", "(Lcom/android/billingclient/api/g;)V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements com.android.billingclient.api.d {
        c() {
        }

        private final void d() {
            Handler handler = MyTabContentView.this.billingServiceReconnectHandler;
            if (handler == null) {
                C1346t.w("billingServiceReconnectHandler");
                handler = null;
            }
            final MyTabContentView myTabContentView = MyTabContentView.this;
            handler.postDelayed(new Runnable() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y3
                @Override // java.lang.Runnable
                public final void run() {
                    MyTabContentView.c.e(myTabContentView, this);
                }
            }, MyTabContentView.this.reconnectMilliseconds);
            MyTabContentView myTabContentView2 = MyTabContentView.this;
            myTabContentView2.reconnectMilliseconds = Math.min(myTabContentView2.reconnectMilliseconds * ((long) 2), 900000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(MyTabContentView myTabContentView, c cVar) {
            com.android.billingclient.api.b bVar = myTabContentView.billingClient;
            if (bVar == null) {
                C1346t.w("billingClient");
                bVar = null;
            }
            bVar.g(cVar);
        }

        public void a(com.android.billingclient.api.g billingResult) {
            C1346t.f(billingResult, "billingResult");
            MyTabContentView.this.reconnectMilliseconds = 1000L;
        }

        public void b() {
            d();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Purchase) t).d()), Long.valueOf(((Purchase) t2).d()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((TicketInfoV7) t).eh(), ((TicketInfoV7) t2).eh());
        }
    }

    public /* synthetic */ MyTabContentView(Context context, AttributeSet attributeSet, int i, InterfaceC1457a interfaceC1457a, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, interfaceC1457a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G A4(MyTabContentView myTabContentView, Context context) {
        U7.q1.v(myTabContentView, PhotoMapActivity.INSTANCE.a(context));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G A5(List list, MyTabContentView myTabContentView, Long l) {
        Date dateP;
        C1346t.c(list);
        TicketReservationV2 ticketReservationV2S = C1911O0.s(list);
        if (ticketReservationV2S instanceof TicketReservationV2) {
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().x1("")}, null, null, 6, null);
            if (C1911O0.T(ticketReservationV2S)) {
                ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_purchase_open_ticket_completion, 0, 0, 8, null).Q();
                w7.d dVar = w7.d.a;
                Context context = myTabContentView.getContext();
                C1346t.e(context, "getContext(...)");
                dVar.k(context, w7.b.M0);
            } else {
                if (((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getIsNeededTicketNotice()) {
                    ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_reservation_completion, 0, 0, 8, null).Q();
                    w7.d dVar2 = w7.d.a;
                    Context context2 = myTabContentView.getContext();
                    C1346t.e(context2, "getContext(...)");
                    dVar2.k(context2, w7.b.M0);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof TicketReservationV2) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((TicketReservationV2) it.next()).bn());
                }
                Date dateP2 = C1911O0.P(ticketReservationV2S);
                C1346t.c(dateP2);
                myTabContentView.v8(dateP2, arrayList2);
            }
        } else {
            if (ticketReservationV2S instanceof b8.i) {
                ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_mobile_order_completion, 0, 0, 8, null).Q();
            } else if (!(ticketReservationV2S instanceof R7.h) && !(ticketReservationV2S instanceof U7.q) && !(ticketReservationV2S instanceof h8.f) && !(ticketReservationV2S instanceof i8.c)) {
                ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_reservation_completion, 0, 0, 8, null).Q();
                w7.d dVar3 = w7.d.a;
                Context context3 = myTabContentView.getContext();
                C1346t.e(context3, "getContext(...)");
                dVar3.k(context3, w7.b.M0);
            }
            Date dateJ = (ticketReservationV2S == null || (dateP = C1911O0.P(ticketReservationV2S)) == null) ? null : C1940p.j(dateP);
            boolean zA = C1346t.a(dateJ, ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate());
            boolean Z = C1321q.Z(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).s(), dateJ);
            ArrayList arrayList3 = new ArrayList();
            if (zA) {
                arrayList3.add(myTabContentView.getActionCreator().M0(dateJ));
            } else if (Z) {
                arrayList3.add(myTabContentView.getActionCreator().m1(dateJ));
            } else {
                arrayList3.add(myTabContentView.getActionCreator().P0());
                arrayList3.add(myTabContentView.getActionCreator().m1(dateJ));
            }
            p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
            Ka.a[] aVarArr = (Ka.a[]) arrayList3.toArray(new Ka.a[0]);
            p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G A7(MyTabContentView myTabContentView, List list) {
        myTabContentView.myAdapter.f1(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G B6(final MyTabContentView myTabContentView, final PhotoPendingPurchaseData photoPendingPurchaseData) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().d0()}, null, null, 6, null);
        f8.s sVar = f8.s.a;
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        sVar.f(context, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.B0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.C6(this.a, photoPendingPurchaseData);
            }
        }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.C0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.D6(this.a);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G C6(MyTabContentView myTabContentView, PhotoPendingPurchaseData photoPendingPurchaseData) {
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        p070x8.N2 actionCreator = myTabContentView.getActionCreator();
        C1346t.c(photoPendingPurchaseData);
        p066w8.q.g(asyncDispatcher, new Ka.a[]{actionCreator.i1(photoPendingPurchaseData)}, null, "error_tag_request_checkout", 2, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G C7(MyTabContentView myTabContentView, Date date) {
        myTabContentView.myAdapter.b1(date);
        DateSelectView dateSelectView = (DateSelectView) myTabContentView.findViewById(R.id.date_select_view);
        if (date != null) {
            Iterator<Date> it = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).s().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (C1940p.l(it.next(), date)) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                i = 0;
            }
            if (dateSelectView != null) {
                dateSelectView.setSelectedDatePosition(i);
            }
            myTabContentView.myAdapter.c1(i);
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().X0(date), myTabContentView.getActionCreator().M0(date), myTabContentView.getActionCreator().T0(date), myTabContentView.getActionCreator().E0(date)}, null, null, 6, null);
        } else {
            if (dateSelectView != null) {
                dateSelectView.setSelectedDatePosition(0);
            }
            myTabContentView.myAdapter.c1(0);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G D5(MyTabContentView myTabContentView, TicketViewGenerateEvent ticketViewGenerateEvent) {
        p079za.q<Date, List<TicketInfoV7>> qVarN = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).n();
        if (qVarN != null) {
            List<TicketInfoV7> listB = qVarN.b();
            ArrayList arrayList = new ArrayList(C1321q.v(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketInfoV7) it.next()).fn());
            }
            if (arrayList.contains(ticketViewGenerateEvent.getEncryptTicketNo())) {
                myTabContentView.i8(listB);
                p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().F1(null)}, null, null, 6, null);
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G D6(MyTabContentView myTabContentView) {
        PhotoActivity.Companion companion = PhotoActivity.INSTANCE;
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion, context, P9.j.MY_PHOTO, false, null, null, 28, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static p079za.G E4(InterfaceC1457a interfaceC1457a) {
        InterfaceC1457a.C0172a.c(interfaceC1457a, null, 1, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G E7(MyTabContentView myTabContentView, List list) {
        myTabContentView.myAdapter.a1(list);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G F2(Context context, MyTabContentView myTabContentView) {
        U7.q1.w(myTabContentView, new Intent(context, (Class<?>) UserSettingsActivity.class), 1011);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G F5(MyTabContentView myTabContentView, Y8.H h) {
        Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
        if (selectedDate != null) {
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().T0(selectedDate)}, null, null, 6, null);
        }
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().P0(), myTabContentView.getActionCreator().m1(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G F6(MyTabContentView myTabContentView, String str) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().f0()}, null, null, 6, null);
        com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(str).a();
        C1346t.e(hVarA, "build(...)");
        com.android.billingclient.api.b bVar = myTabContentView.billingClient;
        if (bVar == null) {
            C1346t.w("billingClient");
            bVar = null;
        }
        bVar.a(hVarA, new com.android.billingclient.api.i() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.F0
            public final void a(com.android.billingclient.api.g gVar, String str2) {
                MyTabContentView.G6(gVar, str2);
            }
        });
        PhotoActivity.Companion companion = PhotoActivity.INSTANCE;
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion, context, P9.j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G6(com.android.billingclient.api.g gVar, String str) {
        C1346t.f(gVar, "<unused var>");
        C1346t.f(str, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:158:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:205:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:206:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G G7(MyTabContentView myTabContentView, ActivityResultEvent activityResultEvent) throws ParseException {
        String stringExtra;
        ArrayList<String> stringArrayListExtra;
        Date dateB;
        String string;
        int i;
        String string2;
        String string3;
        MyTabContentView myTabContentView2;
        int requestCode = activityResultEvent.getRequestCode();
        int resultCode = activityResultEvent.getResultCode();
        Intent data = activityResultEvent.getData();
        if (requestCode == 1000) {
            if (resultCode == -1 && data != null) {
                stringExtra = data.getStringExtra("key_result_selected_use_date");
                stringArrayListExtra = data.getStringArrayListExtra("key_result_selected_ticket_nos");
                if (stringExtra != null) {
                    String string4 = myTabContentView.getContext().getString(R.string.label_date_separated_by_hyphen);
                    C1346t.e(string4, "getString(...)");
                    dateB = jp.tokyodisneyresort.portalapp.utils.M.b(stringExtra, string4);
                } else {
                    dateB = null;
                }
                if (dateB != null && stringArrayListExtra != null) {
                    myTabContentView.v8(dateB, stringArrayListExtra);
                }
            }
        } else if (requestCode != 1019) {
            if (requestCode != 1022) {
                if (requestCode != 1035) {
                    if (requestCode != 1036) {
                        if (requestCode != 1045) {
                            if (requestCode != 1046) {
                                switch (requestCode) {
                                    default:
                                        switch (requestCode) {
                                            case 1008:
                                                if (resultCode == -1) {
                                                    Bundle extras = data != null ? data.getExtras() : null;
                                                    String str = "";
                                                    if (extras == null || (string = extras.getString("key_result_entry_request_response_entitlement_id")) == null) {
                                                        string = "";
                                                    }
                                                    boolean z = extras != null ? extras.getBoolean("key_result_reacquire_cache", false) : false;
                                                    if (extras != null && (string2 = extras.getString("key_result_winning_group_show_id")) != null) {
                                                        str = string2;
                                                    }
                                                    boolean zI0 = Ua.s.i0(string);
                                                    boolean zI1 = Ua.s.i0(str);
                                                    ArrayList arrayList = new ArrayList();
                                                    if (!zI0) {
                                                        arrayList.add(myTabContentView.getActionCreator().B1(string));
                                                    } else if (!zI1) {
                                                        arrayList.add(myTabContentView.getActionCreator().z1(str));
                                                    }
                                                    if (z) {
                                                        Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
                                                        arrayList.add(myTabContentView.getActionCreator().P0());
                                                        arrayList.add(myTabContentView.getActionCreator().m1(selectedDate));
                                                        if (selectedDate != null) {
                                                            arrayList.add(myTabContentView.getActionCreator().X0(selectedDate));
                                                            if (zI0) {
                                                                arrayList.add(myTabContentView.getActionCreator().M0(selectedDate));
                                                            }
                                                            i = 0;
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().w0()}, null, null, 6, null);
                                                        } else {
                                                            i = 0;
                                                        }
                                                    } else {
                                                        i = 0;
                                                    }
                                                    p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
                                                    Ka.a[] aVarArr = (Ka.a[]) arrayList.toArray(new Ka.a[i]);
                                                    p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
                                                }
                                                break;
                                            case 1009:
                                                if (resultCode == -1) {
                                                    if ((data != null ? data.getStringExtra("key_service_offered_entitlement_id") : null) == null) {
                                                        Bundle extras2 = data != null ? data.getExtras() : null;
                                                        if (extras2 != null ? extras2.getBoolean("key_result_reacquire_cache", false) : false) {
                                                            Date selectedDate2 = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
                                                            ArrayList arrayListG = C1321q.g(myTabContentView.getActionCreator().P0(), myTabContentView.getActionCreator().m1(selectedDate2));
                                                            if (selectedDate2 != null) {
                                                                arrayListG.add(myTabContentView.getActionCreator().X0(selectedDate2));
                                                                arrayListG.add(myTabContentView.getActionCreator().M0(selectedDate2));
                                                            }
                                                            p066w8.q<MyTabContent> asyncDispatcher2 = myTabContentView.getAsyncDispatcher();
                                                            Ka.a[] aVarArr2 = (Ka.a[]) arrayListG.toArray(new Ka.a[0]);
                                                            p066w8.q.g(asyncDispatcher2, (Ka.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length), null, null, 6, null);
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().w0()}, null, null, 6, null);
                                                        }
                                                        if (extras2 != null && (string3 = extras2.getString("key_result_new_reservation_receipt_no")) != null) {
                                                            u8(myTabContentView, string3, null, 2, null);
                                                        }
                                                    } else {
                                                        myTabContentView.u5(data);
                                                    }
                                                }
                                                break;
                                            case 1010:
                                                break;
                                            case 1011:
                                                if (resultCode == -1) {
                                                    p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().y0(data != null ? data.getExtras() : null)}, p066w8.u.FULL_SCREEN, null, 4, null);
                                                }
                                                break;
                                            case 1012:
                                                if (resultCode == -1) {
                                                    myTabContentView.isSelectedUserAvatar = true;
                                                    p066w8.q.g(myTabContentView.getUserAsyncDispatcher(), new Ka.a[]{myTabContentView.getUserActions().a0()}, null, null, 6, null);
                                                }
                                                break;
                                            case 1013:
                                                if (resultCode == -1) {
                                                    myTabContentView.r8(data != null ? data.getStringExtra("key_offered_entitlement_id") : null, data != null ? data.getStringExtra("key_offered_standby_pass_message") : null, 1015, data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_standby_pass_snack_bar_title", true)) : null);
                                                }
                                                break;
                                            default:
                                                switch (requestCode) {
                                                    case 1015:
                                                        if (resultCode == -1) {
                                                            if (data != null ? data.getBooleanExtra("key_fastpass_canceled", false) : false) {
                                                                myTabContentView2 = myTabContentView;
                                                                ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_fastpass_cancel_finish, -1, 0, 8, null).Q();
                                                            } else {
                                                                myTabContentView2 = myTabContentView;
                                                            }
                                                            p066w8.q.g(myTabContentView2.getAsyncDispatcher(), new Ka.a[]{myTabContentView2.getActionCreator().M0(((MyTabContent) myTabContentView2.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView2.getUserAsyncDispatcher(), new Ka.a[]{myTabContentView2.getUserActions().Y()}, null, null, 6, null);
                                                            p066w8.q.g(myTabContentView2.getAsyncDispatcher(), new Ka.a[]{myTabContentView2.getActionCreator().X0(((MyTabContent) myTabContentView2.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
                                                            X8.a.a.b(new Y8.k());
                                                        }
                                                        break;
                                                    case 1016:
                                                        if (resultCode == -1) {
                                                            Serializable serializableExtra = data != null ? data.getSerializableExtra("key_spotlight") : null;
                                                            SpotLightDetailActivity.SpotlightSerializable spotlightSerializable = serializableExtra instanceof SpotLightDetailActivity.SpotlightSerializable ? (SpotLightDetailActivity.SpotlightSerializable) serializableExtra : null;
                                                            O7.A0 spotlightButtonAction = spotlightSerializable != null ? spotlightSerializable.getSpotlightButtonAction() : null;
                                                            int i2 = spotlightButtonAction == null ? -1 : b.a[spotlightButtonAction.ordinal()];
                                                            if (i2 == -1) {
                                                                String stringExtra2 = data != null ? data.getStringExtra("key_web_view_action") : null;
                                                                if (C1346t.a(stringExtra2, "STANDBY_PASS")) {
                                                                    myTabContentView.r8(data.getStringExtra("key_offered_entitlement_id"), data.getStringExtra("key_offered_standby_pass_message"), 1015, Boolean.valueOf(data.getBooleanExtra("key_is_visible_standby_pass_snack_bar_title", true)));
                                                                } else if (C1346t.a(stringExtra2, "PREMIER_ACCESS")) {
                                                                    myTabContentView.r8(data.getStringExtra("key_offered_entitlement_id"), data.getStringExtra("key_offered_next_selection_time"), 1024, Boolean.valueOf(data.getBooleanExtra("key_is_visible_premier_access_snack_bar_title", true)));
                                                                }
                                                            } else if (i2 == 1) {
                                                                s8(myTabContentView, data.getStringExtra("key_result_entry_request_response_entitlement_id"), null, null, null, 12, null);
                                                            } else if (i2 == 2) {
                                                                s8(myTabContentView, data.getStringExtra("key_offered_entitlement_id"), data.getStringExtra("key_offered_next_selection_time"), 1024, null, 8, null);
                                                            } else if (i2 == 3) {
                                                                s8(myTabContentView, data.getStringExtra("key_offered_entitlement_id_priority_pass"), data.getStringExtra("key_offered_next_selection_time_priority_pass"), 1036, null, 8, null);
                                                            }
                                                        }
                                                        break;
                                                    case 1017:
                                                        if (resultCode == -1) {
                                                            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().D1()}, null, null, 6, null);
                                                        }
                                                        break;
                                                    default:
                                                        switch (requestCode) {
                                                            case 1025:
                                                                if (resultCode == -1) {
                                                                    myTabContentView.u5(data);
                                                                }
                                                                break;
                                                            case 1026:
                                                                if (resultCode == -1) {
                                                                    stringExtra = data.getStringExtra("key_result_selected_use_date");
                                                                    stringArrayListExtra = data.getStringArrayListExtra("key_result_selected_ticket_nos");
                                                                    if (stringExtra != null) {
                                                                        String string5 = myTabContentView.getContext().getString(R.string.label_date_separated_by_hyphen);
                                                                        C1346t.e(string5, "getString(...)");
                                                                        dateB = jp.tokyodisneyresort.portalapp.utils.M.b(stringExtra, string5);
                                                                    } else {
                                                                        dateB = null;
                                                                    }
                                                                    if (dateB != null) {
                                                                        myTabContentView.v8(dateB, stringArrayListExtra);
                                                                    }
                                                                }
                                                                break;
                                                            case 1027:
                                                                if (resultCode == -1) {
                                                                    myTabContentView.q8(true);
                                                                }
                                                                break;
                                                            case 1028:
                                                                if (resultCode == -1) {
                                                                    Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
                                                                    Context context = myTabContentView.getContext();
                                                                    C1346t.e(context, "getContext(...)");
                                                                    U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(companion, context, O7.y0.c, null, null, 8, null), 1004);
                                                                }
                                                                break;
                                                            case 1029:
                                                                if (resultCode == -1) {
                                                                    Tvc2WebViewActivity.Companion companion2 = Tvc2WebViewActivity.INSTANCE;
                                                                    Context context2 = myTabContentView.getContext();
                                                                    C1346t.e(context2, "getContext(...)");
                                                                    U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(companion2, context2, O7.y0.d, null, null, 8, null), 1004);
                                                                }
                                                                break;
                                                            case 1030:
                                                                if (resultCode == -1) {
                                                                    Tvc2WebViewActivity.Companion companion3 = Tvc2WebViewActivity.INSTANCE;
                                                                    Context context3 = myTabContentView.getContext();
                                                                    C1346t.e(context3, "getContext(...)");
                                                                    U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(companion3, context3, O7.y0.e, null, null, 8, null), 1004);
                                                                }
                                                                break;
                                                            case 1031:
                                                                if (resultCode == -1) {
                                                                    Tvc2WebViewActivity.Companion companion4 = Tvc2WebViewActivity.INSTANCE;
                                                                    Context context4 = myTabContentView.getContext();
                                                                    C1346t.e(context4, "getContext(...)");
                                                                    U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(companion4, context4, O7.y0.f, null, null, 8, null), 1004);
                                                                }
                                                                break;
                                                            case 1032:
                                                                if (resultCode == -1) {
                                                                    Tvc2WebViewActivity.Companion companion5 = Tvc2WebViewActivity.INSTANCE;
                                                                    Context context5 = myTabContentView.getContext();
                                                                    C1346t.e(context5, "getContext(...)");
                                                                    U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(companion5, context5, O7.y0.b, null, null, 8, null), 1004);
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    case 1004:
                                    case 1005:
                                    case 1006:
                                        if (resultCode == -1) {
                                            myTabContentView.t5(data);
                                        }
                                        break;
                                }
                                return p079za.G.a;
                            }
                            String stringExtra3 = data != null ? data.getStringExtra("key_offered_entitlement_id_nonstandard_detail") : null;
                            if (resultCode == -1 && stringExtra3 != null) {
                                s8(myTabContentView, stringExtra3, null, 1046, null, 8, null);
                            }
                        } else if (!myTabContentView.isRefreshing) {
                            myTabContentView.isRefreshing = true;
                            myTabContentView.getOnRetryRefresh().invoke();
                            myTabContentView.W7(p066w8.u.REFRESH_FROM_TICKET);
                        }
                    } else if (resultCode == -1) {
                        if (data != null ? data.getBooleanExtra("key_fastpass_canceled", false) : false) {
                            ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, R.string.label_priority_pass_cancel_finish, -1, 0, 8, null).Q();
                        }
                        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().M0(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
                        p066w8.q.g(myTabContentView.getUserAsyncDispatcher(), new Ka.a[]{myTabContentView.getUserActions().Y()}, null, null, 6, null);
                    }
                } else if (resultCode == -1) {
                    s8(myTabContentView, data != null ? data.getStringExtra("key_offered_entitlement_id_priority_pass") : null, data != null ? data.getStringExtra("key_offered_next_selection_time_priority_pass") : null, 1036, null, 8, null);
                }
            } else if (resultCode == -1) {
                myTabContentView.r8(data != null ? data.getStringExtra("key_offered_entitlement_id") : null, data != null ? data.getStringExtra("key_offered_next_selection_time") : null, 1024, data != null ? Boolean.valueOf(data.getBooleanExtra("key_is_visible_premier_access_snack_bar_title", true)) : null);
            }
        } else if (resultCode == -1) {
            PhotoActivity.Companion companion6 = PhotoActivity.INSTANCE;
            Context context6 = myTabContentView.getContext();
            C1346t.e(context6, "getContext(...)");
            U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion6, context6, P9.j.MY_PHOTO, false, null, null, 28, null));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean H5(List list) {
        C1346t.c(list);
        return Boolean.valueOf(!list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean I5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I6(MyTabContentView myTabContentView, Y8.t tVar) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().M0(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I7(MyTabContentView myTabContentView, ActivityReenterEvent activityReenterEvent) {
        int resultCode = activityReenterEvent.getResultCode();
        Intent data = activityReenterEvent.getData();
        if (resultCode == -1 && data != null) {
            Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
            Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().H1(loginSession != null ? loginSession.f() : false), myTabContentView.getActionCreator().P0(), myTabContentView.getActionCreator().m1(selectedDate), myTabContentView.getActionCreator().X0(selectedDate), myTabContentView.getActionCreator().M0(selectedDate), myTabContentView.getActionCreator().E0(selectedDate)}, null, null, 6, null);
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().w0()}, null, null, 6, null);
        }
        return p079za.G.a;
    }

    public static p079za.G J2(MyTabContentView myTabContentView) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1017));
        } else {
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().D1()}, null, null, 6, null);
        }
        return p079za.G.a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G J3(MyTabContentView myTabContentView, Context context, P7.e reservation) {
        U7.o oVar;
        U7.c cVar;
        U7.c cVar2;
        C1346t.f(reservation, "reservation");
        if (reservation instanceof R7.h) {
            U7.q1.v(myTabContentView, EntryRequestInfoActivity.INSTANCE.a(context, (R7.h) reservation, ta.n.c.b));
        } else if (reservation instanceof U7.c) {
            U7.c cVar3 = (U7.c) reservation;
            if (C1959z.x(cVar3)) {
                if (C1959z.t(cVar3, new Date(), ((reservation instanceof h8.f) && ((h8.f) reservation).a6() == O7.l.c) ? EnumC1956x.TIME_LONG : EnumC1956x.TIME_SHORT)) {
                    U7.q1.v(myTabContentView, FastPassInfoActivity.INSTANCE.a(context, cVar3));
                } else {
                    C0684x.a.a(context, cVar3);
                }
            } else if (reservation instanceof U7.o) {
                oVar = (U7.o) reservation;
                if (oVar.b() == O7.p.i) {
                    cVar2 = (U7.c) reservation;
                    if (C1959z.j(cVar2) || !oVar.ge().after(new Date())) {
                        C0684x.a.a(context, cVar2);
                    } else {
                        U7.q1.v(myTabContentView, FastPassInfoActivity.INSTANCE.a(context, cVar2));
                    }
                } else {
                    cVar = (U7.c) reservation;
                    if (C1959z.j(cVar)) {
                        U7.q1.v(myTabContentView, FastPassInfoActivity.INSTANCE.a(context, cVar));
                    } else {
                        C0684x.a.a(context, cVar);
                    }
                }
            }
        } else if (reservation instanceof U7.o) {
            oVar = (U7.o) reservation;
            if (oVar.b() == O7.p.i) {
                cVar2 = (U7.c) reservation;
                if (C1959z.j(cVar2)) {
                    C0684x.a.a(context, cVar2);
                } else {
                    C0684x.a.a(context, cVar2);
                }
            } else {
                cVar = (U7.c) reservation;
                if (C1959z.j(cVar)) {
                    U7.q1.v(myTabContentView, FastPassInfoActivity.INSTANCE.a(context, cVar));
                } else {
                    C0684x.a.a(context, cVar);
                }
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G J5(MyTabContentView myTabContentView, List list) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().d1(C1321q.k())}, null, null, 6, null);
        if (((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getIsNeededTicketNotice()) {
            C1346t.c(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p058ta.l lVar = (p058ta.l) it.next();
                X8.a aVar = X8.a.a;
                Context context = myTabContentView.getContext();
                C1346t.e(context, "getContext(...)");
                aVar.b(new ShowSnackbarEvent(lVar.j(context)));
            }
        } else {
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().X(true)}, null, null, 6, null);
        }
        Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().P0(), myTabContentView.getActionCreator().m1(selectedDate), myTabContentView.getActionCreator().X0(selectedDate)}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().w0()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K6(MyTabContentView myTabContentView, DeepLinkStartServiceResultEvent deepLinkStartServiceResultEvent) {
        Bundle extras;
        String string;
        Q7.b result = deepLinkStartServiceResultEvent.getResult();
        if (result instanceof Q7.b.d) {
            Intent intentA = deepLinkStartServiceResultEvent.getResult().a();
            if (intentA != null && (extras = intentA.getExtras()) != null && (string = extras.getString("key_result_new_reservation_receipt_no")) != null) {
                u8(myTabContentView, string, null, 2, null);
            }
        } else if (result instanceof Q7.b.b) {
            v7.f fVar = v7.f.a;
            fVar.P0(b8.h.b);
            Intent intentA2 = deepLinkStartServiceResultEvent.getResult().a();
            fVar.N0(intentA2 != null ? intentA2.getStringExtra("key_mobile_order_id") : null);
            myTabContentView.p5();
        } else if (result instanceof Q7.b.c) {
            myTabContentView.u5(deepLinkStartServiceResultEvent.getResult().a());
        } else if (result instanceof Q7.b.e) {
            myTabContentView.t5(deepLinkStartServiceResultEvent.getResult().a());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K7(final MyTabContentView myTabContentView, C0578d c0578d) {
        v7.f.a.f1((String) null);
        X8.a.a.b(new ShowDialogEvent(L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.L7(this.a, (L8.Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G L2(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1030));
        } else {
            U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, context, O7.y0.e, c1179i0.getSelectedDate(), null, 8, null), 1004);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G L5(MyTabContentView myTabContentView, List list) {
        C1346t.c(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O7.K0 k0 = (O7.K0) it.next();
            Context context = myTabContentView.getContext();
            C1346t.e(context, "getContext(...)");
            A9.a.TicketDeleteNotice ticketDeleteNoticeB = C1925g1.b(k0, context);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent((A9.a.TicketDeleteNotice) it2.next()));
        }
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().j0()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G L7(MyTabContentView myTabContentView, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(myTabContentView.getContext().getString(R.string.label_ticket_receive_function_close_dialog_message));
        build.c(true);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G M3(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1028));
        } else {
            U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, context, O7.y0.c, c1179i0.getSelectedDate(), null, 8, null), 1004);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M6(MyTabContentView myTabContentView, List list) {
        myTabContentView.myAdapter.y0(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G N2(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        U7.q1.v(myTabContentView, ExperienceShareActivity.Companion.c(ExperienceShareActivity.INSTANCE, context, Z8.e.GROUP_MEMBER_LIST, c1179i0.getSelectedDate(), null, 8, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N5(MyTabContentView myTabContentView, SpotlightResponse spotlightResponse) {
        io.realm.W wK;
        C1179i0 c1179i0 = myTabContentView.myAdapter;
        if (spotlightResponse == null || (wK = spotlightResponse.Zm()) == null) {
            wK = C1321q.k();
        }
        c1179i0.g1(wK);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N7(MyTabContentView myTabContentView, C0581g c0581g) {
        String strN = v7.f.a.n();
        if (strN != null) {
            Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
            if (loginSession != null ? loginSession.f() : false) {
                p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().b1(strN)}, null, null, 6, null);
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1021));
            }
        }
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G O4(MyTabContentView myTabContentView, Context context, O7.i dataUtilization) {
        C1346t.f(dataUtilization, "dataUtilization");
        C1277e c1277e = C1277e.a;
        UserInfoRealmObject userInfo = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getUserInfo();
        U7.q1.v(myTabContentView, BrazeRoutingActivity.INSTANCE.a(context, c1277e.d(userInfo != null ? userInfo.en() : null, dataUtilization.e(), dataUtilization.a())));
        Card cardB = dataUtilization.b();
        if (cardB != null) {
            cardB.logClick();
        }
        myTabContentView.getGaTracker().u1(dataUtilization.d());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P5(final MyTabContentView myTabContentView, RequestStatus requestStatus) {
        Ka.l<Ka.a<p079za.G>, p079za.G> onRefreshScreenCompleted;
        p066w8.s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        if (displayType == p066w8.u.FULL_SCREEN && (progress == p066w8.s.REQUESTING || progress == p066w8.s.SUCCEEDED)) {
            X8.a.a.b(new LoadingDialogEvent(progress, displayType, "LoadingBlurDialogFragment"));
        } else if (displayType == p066w8.u.FLOATING_BUTTON && progress == p066w8.s.SUCCEEDED) {
            Ka.l<Ka.a<p079za.G>, p079za.G> onRefreshScreenCompleted2 = myTabContentView.getOnRefreshScreenCompleted();
            if (onRefreshScreenCompleted2 != null) {
                onRefreshScreenCompleted2.invoke(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.D0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.Q5(this.a);
                    }
                });
            }
        } else if (displayType == p066w8.u.REFRESH_FROM_TICKET && progress == p066w8.s.SUCCEEDED && (onRefreshScreenCompleted = myTabContentView.getOnRefreshScreenCompleted()) != null) {
            onRefreshScreenCompleted.invoke(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.E0
                @Override // Ka.a
                public final Object invoke() {
                    return MyTabContentView.R5(this.a);
                }
            });
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P6(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G P7(MyTabContentView myTabContentView, ShowToastEvent showToastEvent) {
        ShortMessage.Companion.d(ShortMessage.INSTANCE, myTabContentView, showToastEvent.getResId(), 0, 0, 8, null).Q();
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G Q3(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1031));
        } else {
            U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, context, O7.y0.f, c1179i0.getSelectedDate(), null, 8, null), 1004);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q5(MyTabContentView myTabContentView) {
        myTabContentView.s5(true);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Q6(MyTabContentView myTabContentView, Boolean bool) {
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        boolean zO5 = myTabContentView.o5(context);
        Context context2 = myTabContentView.getContext();
        C1346t.e(context2, "getContext(...)");
        boolean zV5 = myTabContentView.v5(context2);
        if (((LocationState) myTabContentView.getLocationWrapper().getStore().b()).getIsInPark()) {
            v7.f fVar = v7.f.a;
            if (fVar.K().before(C1294p.b()) && (!zO5 || !zV5)) {
                fVar.e1(C1294p.b());
                X8.a aVar = X8.a.a;
                Context context3 = myTabContentView.getContext();
                C1346t.e(context3, "getContext(...)");
                aVar.b(new ShowDialogEvent(myTabContentView.q5(context3), "OlcBlurDialogFragment"));
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G R4(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1029));
        } else {
            U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, context, O7.y0.d, c1179i0.getSelectedDate(), null, 8, null), 1004);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R5(MyTabContentView myTabContentView) {
        myTabContentView.s5(false);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G R7(MyTabContentView myTabContentView, PartyGroup partyGroup) {
        v7.f.a.G0((String) null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().b0()}, null, null, 6, null);
        myTabContentView.W7(p066w8.u.NONE);
        Date dateZm = partyGroup.Zm();
        String string = myTabContentView.getContext().getString(R.string.label_date_format_7);
        C1346t.e(string, "getString(...)");
        String string2 = myTabContentView.getContext().getString(R.string.label_experience_share_group_joined_message, jp.tokyodisneyresort.portalapp.utils.M.a(dateZm, string));
        C1346t.e(string2, "getString(...)");
        ShortMessage.Companion.e(ShortMessage.INSTANCE, myTabContentView, string2, 0, 0, 8, null).Q();
        myTabContentView.getGaTracker().f0();
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S6(MyTabContentView myTabContentView, Y8.I i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(myTabContentView.getActionCreator().P0());
        Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
        if (selectedDate != null) {
            arrayList.add(myTabContentView.getActionCreator().X0(selectedDate));
            arrayList.add(myTabContentView.getActionCreator().M0(selectedDate));
        }
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        Ka.a[] aVarArr = (Ka.a[]) arrayList.toArray(new Ka.a[0]);
        p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().w0()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S7(com.android.billingclient.api.g gVar, List list) {
        C1346t.f(gVar, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T7() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean U5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U6(MyTabContentView myTabContentView, Y8.q qVar) {
        myTabContentView.W7(p066w8.u.NONE);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U7() {
        return p079za.G.a;
    }

    public static p079za.G V2(MyTabContentView myTabContentView, C1178i c1178i, int i) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().m1(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).s().get(i))}, null, null, 6, null);
        c1178i.w();
        return p079za.G.a;
    }

    public static p079za.G V4(MyTabContentView myTabContentView) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        myTabContentView.q8(loginSession != null ? loginSession.f() : false);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G V5(final MyTabContentView myTabContentView, final B8.a aVar) {
        String errorTag = aVar.getErrorTag();
        int iHashCode = errorTag.hashCode();
        if (iHashCode != -1074867659) {
            if (iHashCode != 315286738) {
                if (iHashCode == 1669262077 && errorTag.equals("error_tag_request_mobile_order")) {
                    Context context = myTabContentView.getContext();
                    C1346t.e(context, "getContext(...)");
                    jp.tokyodisneyresort.portalapp.utils.K.s(context, aVar.getError(), new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.a6();
                        }
                    }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.b6(this.a, aVar);
                        }
                    }, jp.tokyodisneyresort.portalapp.utils.L.SNACKBAR, null, false, 96, null);
                }
            } else if (errorTag.equals("error_tag_request_checkout")) {
                if (C1946s.m0(aVar.getError())) {
                    PhotoActivity.Companion companion = PhotoActivity.INSTANCE;
                    Context context2 = myTabContentView.getContext();
                    C1346t.e(context2, "getContext(...)");
                    U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion, context2, P9.j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
                    return p079za.G.a;
                }
                if (C1946s.n0(aVar.getError()) || C1946s.o0(aVar.getError()) || C1946s.l0(aVar.getError()) || C1946s.q0(aVar.getError()) || C1946s.j0(aVar.getError())) {
                    final L8.Y yB = L8.Y.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J0
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return MyTabContentView.W5(aVar, myTabContentView, (L8.Y.a) obj);
                        }
                    });
                    yB.g0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.X5(yB);
                        }
                    });
                    X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
                    return p079za.G.a;
                }
                if (!C1946s.t0(aVar.getError())) {
                    Context context3 = myTabContentView.getContext();
                    C1346t.e(context3, "getContext(...)");
                    jp.tokyodisneyresort.portalapp.utils.K.s(context3, aVar.getError(), new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.Y5(this.a);
                        }
                    }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.Z5(this.a, aVar);
                        }
                    }, jp.tokyodisneyresort.portalapp.utils.L.DIALOG, null, false, 96, null);
                    return p079za.G.a;
                }
                L8.Y.Companion companion2 = L8.Y.INSTANCE;
                Throwable error = aVar.getError();
                Context context4 = myTabContentView.getContext();
                C1346t.e(context4, "getContext(...)");
                X8.a.a.b(new ShowDialogEvent(companion2.d(C1946s.h(error, context4, false, null, 6, null)), "OlcBlurDialogFragment"));
                return p079za.G.a;
            }
        } else if (errorTag.equals("error_tag_request_pending_purchase")) {
            if (!C1946s.s0(aVar.getError())) {
                PhotoActivity.Companion companion3 = PhotoActivity.INSTANCE;
                Context context5 = myTabContentView.getContext();
                C1346t.e(context5, "getContext(...)");
                U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion3, context5, P9.j.MY_PHOTO, false, null, null, 28, null));
                return p079za.G.a;
            }
            v7.f fVar = v7.f.a;
            List listE1 = C1321q.e1(fVar.H());
            listE1.add(myTabContentView.latestPurchaseToken);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE1) {
                if (!Ua.s.i0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            fVar.b1(C1321q.b0(arrayList));
            PhotoActivity.Companion companion4 = PhotoActivity.INSTANCE;
            Context context6 = myTabContentView.getContext();
            C1346t.e(context6, "getContext(...)");
            U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion4, context6, P9.j.MY_PHOTO, false, null, null, 28, null));
            return p079za.G.a;
        }
        myTabContentView.getOnFinishRefresh().invoke();
        X8.a aVar2 = X8.a.a;
        aVar2.b(new LoadingDialogEvent(p066w8.s.SUCCEEDED, p066w8.u.FULL_SCREEN, "LoadingBlurDialogFragment"));
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().Z()}, null, null, 6, null);
        C1346t.c(aVar);
        ApiException apiExceptionA = C1946s.a(aVar);
        boolean zC = apiExceptionA != null ? apiExceptionA.c(new String[]{"error.party.group.notFound", "error.party.group.pastDate", "error.party.group.alreadyJoined", "error.party.sameGroup.alreadyJoined", "error.party.group.alreadyDissolved", "error.party.group.capacityOver"}) : false;
        v7.f fVar2 = v7.f.a;
        if (!(fVar2.L() == null && fVar2.n() == null) && C1946s.R(aVar.getError())) {
            Throwable error2 = aVar.getError();
            Context context7 = myTabContentView.getContext();
            C1346t.e(context7, "getContext(...)");
            myTabContentView.c8(C1946s.h(error2, context7, false, null, 6, null));
        } else if (zC) {
            fVar2.G0((String) null);
            Throwable error3 = aVar.getError();
            Context context8 = myTabContentView.getContext();
            C1346t.e(context8, "getContext(...)");
            jp.tokyodisneyresort.portalapp.utils.K.S(C1946s.h(error3, context8, false, null, 6, null));
        } else {
            ApiException apiExceptionA2 = C1946s.a(aVar);
            if (apiExceptionA2 == null || !C1946s.T(apiExceptionA2)) {
                fVar2.f1((String) null);
                fVar2.G0((String) null);
                Ka.a aVar3 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.d6(this.a);
                    }
                };
                Ka.a aVar4 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.R0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.e6(this.a, aVar);
                    }
                };
                Context context9 = myTabContentView.getContext();
                C1346t.e(context9, "getContext(...)");
                jp.tokyodisneyresort.portalapp.utils.K.s(context9, aVar.getError(), aVar3, aVar4, null, null, false, 112, null);
            } else {
                fVar2.f1((String) null);
                Throwable error4 = aVar.getError();
                Context context10 = myTabContentView.getContext();
                C1346t.e(context10, "getContext(...)");
                String strH = C1946s.h(error4, context10, false, Integer.valueOf(R.string.label_not_found_ticket_error), 2, null);
                if (myTabContentView.isRefreshing) {
                    String string = myTabContentView.getContext().getString(R.string.label_snack_bar_title_error);
                    C1346t.e(string, "getString(...)");
                    aVar2.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, strH, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P0
                        @Override // Ka.a
                        public final Object invoke() {
                            return MyTabContentView.c6();
                        }
                    }, null)));
                } else {
                    Context context11 = myTabContentView.getContext();
                    C1346t.e(context11, "getContext(...)");
                    jp.tokyodisneyresort.portalapp.utils.K.H(context11, null, strH, null, 10, null);
                }
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static p079za.G W2(InterfaceC1457a interfaceC1457a) {
        InterfaceC1457a.C0172a.d(interfaceC1457a, null, 1, null);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G W4(MyTabContentView myTabContentView, Context context, Spotlight spotlight) {
        C1346t.f(spotlight, "spotlight");
        U7.q1.w(myTabContentView, SpotLightDetailActivity.INSTANCE.a(context, spotlight, false), 1016);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G W5(B8.a aVar, MyTabContentView myTabContentView, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = aVar.getError();
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        build.f(C1946s.h(error, context, false, null, 6, null));
        build.d(false);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W6(MyTabContentView myTabContentView, ExperienceShareGroupInvitedManuallyEvent experienceShareGroupInvitedManuallyEvent) {
        myTabContentView.r5(true, p066w8.u.FULL_SCREEN);
        X8.a.a.b(new ExperienceShareGroupInvitedManuallyRefreshCompleteEvent(experienceShareGroupInvitedManuallyEvent.getDate()));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X5(L8.Y y) {
        Context context = y.getContext();
        if (context != null) {
            y.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, context, P9.j.MY_PHOTO, true, null, null, 24, null));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X7(MyTabContentView myTabContentView, boolean z) {
        myTabContentView.s5(z);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Y5(MyTabContentView myTabContentView) {
        PhotoActivity.Companion companion = PhotoActivity.INSTANCE;
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        U7.q1.v(myTabContentView, PhotoActivity.Companion.b(companion, context, P9.j.MY_PHOTO, true, null, null, 24, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G Y6(MyTabContentView myTabContentView, U7.o oVar) {
        if (oVar != null) {
            FastPassInfoActivity.Companion companion = FastPassInfoActivity.INSTANCE;
            Context context = myTabContentView.getContext();
            C1346t.e(context, "getContext(...)");
            U7.q1.v(myTabContentView, companion.a(context, oVar));
        }
        return p079za.G.a;
    }

    private final void Y7(ArrayList<Ka.a<p066w8.h<MyTabContent>>> actions, p066w8.u displayType, String errorTag) {
        actions.add(getActionCreator().P0());
        Date selectedDate = ((MyTabContent) getStoreWrapper().getStore().b()).getSelectedDate();
        if (selectedDate != null) {
            actions.add(getActionCreator().X0(selectedDate));
            actions.add(getActionCreator().M0(selectedDate));
        }
        p066w8.q<MyTabContent> asyncDispatcher = getAsyncDispatcher();
        Ka.a[] aVarArr = (Ka.a[]) actions.toArray(new Ka.a[0]);
        asyncDispatcher.f((Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), displayType, errorTag);
        p066w8.q.g(getUserAsyncDispatcher(), new Ka.a[]{getUserActions().Y()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z5(MyTabContentView myTabContentView, B8.a aVar) {
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        Ka.a[] aVarArrA = aVar.a();
        asyncDispatcher.f((Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), p066w8.u.FULL_SCREEN, "error_tag_request_checkout");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void Z7(MyTabContentView myTabContentView, ArrayList arrayList, p066w8.u uVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = new ArrayList();
        }
        if ((i & 2) != 0) {
            uVar = p066w8.u.NONE;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        myTabContentView.Y7(arrayList, uVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a7(MyTabContentView myTabContentView, UserInfoRealmObject userInfoRealmObject) {
        myTabContentView.myAdapter.d1(myTabContentView.isSelectedUserAvatar);
        myTabContentView.myAdapter.i1(userInfoRealmObject);
        myTabContentView.isSelectedUserAvatar = false;
        return p079za.G.a;
    }

    public static void b4(com.android.billingclient.api.g gVar, String str) {
        C1346t.f(gVar, "<unused var>");
        C1346t.f(str, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b6(MyTabContentView myTabContentView, B8.a aVar) {
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        Ka.a[] aVarArrA = aVar.a();
        asyncDispatcher.f((Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), p066w8.u.FULL_SCREEN, "error_tag_request_mobile_order");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b8() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q c7(Z7.g gVar) {
        return p079za.w.a(gVar.e(), gVar.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c8(String message) {
        Ka.a aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.C1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.d8();
            }
        };
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        jp.tokyodisneyresort.portalapp.utils.K.H(context, null, message, aVar, 2, null);
    }

    public static p079za.G d4(final MyTabContentView myTabContentView, final Context context) {
        final C1178i c1178iB = C1178i.INSTANCE.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.E1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.y2(this.a, context, (C1178i.a) obj);
            }
        });
        c1178iB.d0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.F1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.V2(this.a, c1178iB, ((Integer) obj).intValue());
            }
        });
        X8.a.a.b(new ShowDialogEvent(c1178iB, "DateSelectBottomSheetDialogFragment"));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d6(MyTabContentView myTabContentView) {
        myTabContentView.isRefreshing = false;
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q d7(Ka.l lVar, Object obj) {
        return (p079za.q) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d8() {
        v7.f fVar = v7.f.a;
        fVar.f1((String) null);
        fVar.G0((String) null);
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e5(MyTabContentView myTabContentView, Context context, com.android.billingclient.api.g billingResult, List purchases) {
        boolean z;
        C1346t.f(billingResult, "billingResult");
        C1346t.f(purchases, "purchases");
        if (billingResult.c() != 0) {
            U7.q1.v(myTabContentView, PhotoActivity.Companion.b(PhotoActivity.INSTANCE, context, P9.j.MY_PHOTO, false, null, null, 28, null));
            return;
        }
        if (purchases != null && purchases.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = purchases.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((Purchase) it.next()).c() == 1) {
                z = true;
                break;
            }
        }
        if (purchases.isEmpty() || !z) {
            U7.q1.v(myTabContentView, PhotoActivity.Companion.b(PhotoActivity.INSTANCE, context, P9.j.MY_PHOTO, false, null, null, 28, null));
            return;
        }
        Iterator it2 = C1321q.T0(purchases, new d()).iterator();
        if (it2.hasNext()) {
            Purchase purchase = (Purchase) it2.next();
            if (purchase.g()) {
                com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(purchase.e()).a();
                C1346t.e(hVarA, "build(...)");
                com.android.billingclient.api.b bVar = myTabContentView.billingClient;
                if (bVar == null) {
                    C1346t.w("billingClient");
                    bVar = null;
                }
                bVar.a(hVarA, new com.android.billingclient.api.i() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I1
                    public final void a(com.android.billingclient.api.g gVar, String str) {
                        MyTabContentView.b4(gVar, str);
                    }
                });
                U7.q1.v(myTabContentView, PhotoActivity.Companion.b(PhotoActivity.INSTANCE, context, P9.j.MY_PHOTO, false, null, null, 28, null));
                return;
            }
            if (v7.f.a.H().contains(purchase.e())) {
                U7.q1.v(myTabContentView, PhotoActivity.Companion.b(PhotoActivity.INSTANCE, context, P9.j.MY_PHOTO, false, null, null, 28, null));
                return;
            }
            myTabContentView.latestPurchaseToken = purchase.e();
            p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
            p070x8.N2 actionCreator = myTabContentView.getActionCreator();
            String strE = purchase.e();
            C1346t.e(strE, "getPurchaseToken(...)");
            Object obj = purchase.b().get(0);
            C1346t.e(obj, "get(...)");
            p066w8.q.g(asyncDispatcher, new Ka.a[]{actionCreator.k1(strE, (String) obj)}, null, "error_tag_request_pending_purchase", 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e6(MyTabContentView myTabContentView, B8.a aVar) {
        if (myTabContentView.isRefreshing) {
            myTabContentView.getOnRetryRefresh().invoke();
        }
        p066w8.u uVar = myTabContentView.isRefreshing ? p066w8.u.FLOATING_BUTTON : p066w8.u.NONE;
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), uVar, null, 4, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e7(MyTabContentView myTabContentView, Z7.g gVar) {
        boolean zF = gVar.f();
        myTabContentView.myAdapter.A0(zF);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().Z0(), myTabContentView.getActionCreator().K0(), myTabContentView.getActionCreator().R0(), myTabContentView.getActionCreator().H1(zF), myTabContentView.getActionCreator().P0(), myTabContentView.getActionCreator().m1(C1294p.b())}, null, null, 6, null);
        return p079za.G.a;
    }

    private final void e8(String title, String message, final String entitlementId, final int requestCode) {
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ShowPassDetailNotice(title, message, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.z0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.f8();
            }
        }, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.A0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.g8(this.a, entitlementId, requestCode);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f8() {
        return p079za.G.a;
    }

    public static p079za.G g3(InterfaceC1457a interfaceC1457a) {
        InterfaceC1457a.C0172a.b(interfaceC1457a, null, 1, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Boolean g6(MyTabContentView myTabContentView, B8.a aVar) {
        boolean z;
        if (aVar != null) {
            Context context = myTabContentView.getContext();
            C1346t.e(context, "getContext(...)");
            if (C1936n.p(context) == androidx.lifecycle.h.b.e) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g7(MyTabContentView myTabContentView, TicketGroupV3 ticketGroupV3) {
        myTabContentView.myAdapter.h1(new C1179i0.TicketViewData(ticketGroupV3));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G g8(MyTabContentView myTabContentView, String str, int i) {
        FastPassDetailActivity.Companion companion = FastPassDetailActivity.INSTANCE;
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        U7.q1.w(myTabContentView, FastPassDetailActivity.Companion.b(companion, context, str, false, ta.n.e.b, 4, null), i);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h6(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G i6(final MyTabContentView myTabContentView, final B8.a aVar) {
        myTabContentView.getOnFinishRefresh().invoke();
        p066w8.q.g(myTabContentView.getUserAsyncDispatcher(), new Ka.a[]{myTabContentView.getUserActions().B()}, null, null, 6, null);
        if (!C1346t.a(aVar.getErrorTag(), "error_tag_check_has_visited_ticket")) {
            if (C1946s.p(aVar.getError())) {
                String string = myTabContentView.getContext().getString(R.string.label_auth_account_disable);
                C1346t.e(string, "getString(...)");
                X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice("", string, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.q0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.j6();
                    }
                }, null)));
            } else if (C1946s.q(aVar.getError())) {
                String string2 = myTabContentView.getContext().getString(R.string.label_auth_account_security_locked_out);
                C1346t.e(string2, "getString(...)");
                X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice("", string2, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.r0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.k6();
                    }
                }, null)));
            } else if (C1946s.r(aVar.getError())) {
                String string3 = myTabContentView.getContext().getString(R.string.label_auth_required_email_verification);
                C1346t.e(string3, "getString(...)");
                X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice("", string3, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.l6();
                    }
                }, null)));
            } else if (C1946s.s(aVar.getError())) {
                String string4 = myTabContentView.getContext().getString(R.string.label_error_server_authentication);
                C1346t.e(string4, "getString(...)");
                Context context = myTabContentView.getContext();
                C1346t.e(context, "getContext(...)");
                jp.tokyodisneyresort.portalapp.utils.K.A(context, string4, null, null, 12, null);
            } else {
                Ka.a aVar2 = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.t0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.m6(this.a, aVar);
                    }
                };
                Context context2 = myTabContentView.getContext();
                C1346t.e(context2, "getContext(...)");
                jp.tokyodisneyresort.portalapp.utils.K.s(context2, aVar.getError(), new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.u0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.n6();
                    }
                }, aVar2, null, null, false, 112, null);
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G i7(final MyTabContentView myTabContentView, final List list) {
        Tb.c<R> cVarF = Tb.c.y(500L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.j7(this.a, list, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U0
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.k7(lVar, obj);
            }
        });
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i8(List<? extends TicketInfoV7> ticketInfos) {
        io.realm.W wAn;
        List listT0 = C1321q.T0(ticketInfos, new e());
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketInfoV7) it.next()).fn());
        }
        String str = (String) C1321q.n0(arrayList);
        String string = getContext().getString(R.string.tag_ticket_view, str);
        C1346t.e(string, "getString(...)");
        final z4 z4Var = (z4) findViewWithTag(string);
        TicketGroupV3 ticketGroup = ((MyTabContent) getStoreWrapper().getStore().b()).getTicketGroup();
        if (ticketGroup != null && (wAn = ticketGroup.an()) != null) {
            Iterator it2 = wAn.iterator();
            final int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (C1346t.a(((TicketGroupTicketV3) it2.next()).Zm(), str)) {
                    break;
                } else {
                    i++;
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                z4 z4Var2 = (z4) findViewWithTag(getContext().getString(R.string.tag_ticket_view, (String) it3.next()));
                if (z4Var2 != null) {
                    arrayList2.add(z4Var2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                ((z4) it4.next()).setVisibility(4);
            }
            Tb.c<R> cVarF = Tb.c.y(500L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
            final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return MyTabContentView.j8(this.a, i, arrayList2, z4Var, (Long) obj);
                }
            };
            if (cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p0
                @Override // Xb.b
                public final void a(Object obj) {
                    MyTabContentView.k8(lVar, obj);
                }
            }) != null) {
                return;
            }
        }
        if (z4Var != null) {
            z4Var.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G j6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ff A[EDGE_INSN: B:111:0x01ff->B:80:0x01ff BREAK  A[LOOP:6: B:74:0x01e2->B:79:0x01fd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:53:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fd A[LOOP:6: B:74:0x01e2->B:79:0x01fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0070 A[SYNTHETIC] */
    public static final p079za.G j7(MyTabContentView myTabContentView, List list, Long l) {
        Iterator<P7.e> it;
        int i;
        Iterator<P7.e> it2;
        b8.i iVar;
        Iterator<P7.e> it3;
        i8.c cVar;
        Iterator<P7.e> it4;
        h8.f fVar;
        myTabContentView.myAdapter.x0(list);
        R7.h hVarS = C1911O0.s(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).g());
        if (hVarS != null) {
            p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().x1("")}, null, null, 6, null);
            if (!(hVarS instanceof R7.h)) {
                if (!(hVarS instanceof U7.q)) {
                    if (!(hVarS instanceof U7.o)) {
                        if (hVarS instanceof h8.f) {
                            if (hVarS instanceof i8.c) {
                                if (hVarS instanceof b8.i) {
                                    it = myTabContentView.myAdapter.R().iterator();
                                    i = 0;
                                    while (true) {
                                        if (it.hasNext()) {
                                            i = -1;
                                            break;
                                        }
                                        if (C1346t.a(C1911O0.H(it.next()), C1911O0.H(hVarS))) {
                                            break;
                                            break;
                                        }
                                        i++;
                                    }
                                } else {
                                    it2 = myTabContentView.myAdapter.R().iterator();
                                    i = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            i = -1;
                                            break;
                                        }
                                        iVar = (P7.e) it2.next();
                                        if (!(iVar instanceof b8.i)) {
                                        }
                                        i++;
                                    }
                                }
                            } else {
                                it3 = myTabContentView.myAdapter.R().iterator();
                                i = 0;
                                while (true) {
                                    if (it3.hasNext()) {
                                        i = -1;
                                        break;
                                    }
                                    cVar = (P7.e) it3.next();
                                    if (!(cVar instanceof i8.c)) {
                                    }
                                    i++;
                                }
                            }
                        } else {
                            it4 = myTabContentView.myAdapter.R().iterator();
                            i = 0;
                            while (true) {
                                if (it4.hasNext()) {
                                    i = -1;
                                    break;
                                }
                                fVar = (P7.e) it4.next();
                                if (!(fVar instanceof h8.f)) {
                                }
                                i++;
                            }
                        }
                    } else {
                        U7.o oVar = (U7.o) hVarS;
                        if (oVar.b() != O7.p.j) {
                            if (hVarS instanceof h8.f) {
                                if (hVarS instanceof i8.c) {
                                    if (hVarS instanceof b8.i) {
                                        it = myTabContentView.myAdapter.R().iterator();
                                        i = 0;
                                        while (true) {
                                            if (it.hasNext()) {
                                                i = -1;
                                                break;
                                            }
                                            if (C1346t.a(C1911O0.H(it.next()), C1911O0.H(hVarS))) {
                                                break;
                                            }
                                            i++;
                                        }
                                    } else {
                                        it2 = myTabContentView.myAdapter.R().iterator();
                                        i = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                i = -1;
                                                break;
                                            }
                                            iVar = (P7.e) it2.next();
                                            if (!(iVar instanceof b8.i) && C1346t.a(iVar.d(), ((b8.i) hVarS).d())) {
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                } else {
                                    it3 = myTabContentView.myAdapter.R().iterator();
                                    i = 0;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            i = -1;
                                            break;
                                        }
                                        cVar = (P7.e) it3.next();
                                        if (!(cVar instanceof i8.c) && C1346t.a(((FastPassStandardEntitlementV2) cVar.Pe().get(0)).rl(), ((FastPassStandardEntitlementV2) ((i8.c) hVarS).Pe().get(0)).rl())) {
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            } else {
                                it4 = myTabContentView.myAdapter.R().iterator();
                                i = 0;
                                while (true) {
                                    if (it4.hasNext()) {
                                        i = -1;
                                        break;
                                    }
                                    fVar = (P7.e) it4.next();
                                    if (!(fVar instanceof h8.f) && C1346t.a(((PremierAccessEntitlementV2) fVar.Pe().get(0)).rl(), ((PremierAccessEntitlementV2) ((h8.f) hVarS).Pe().get(0)).rl())) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        } else {
                            Iterator<P7.e> it5 = myTabContentView.myAdapter.R().iterator();
                            i = 0;
                            while (true) {
                                if (!it5.hasNext()) {
                                    i = -1;
                                    break;
                                }
                                U7.o oVar2 = (P7.e) it5.next();
                                if ((oVar2 instanceof U7.o) && C1346t.a(((FastPassNonStandardEntitlementV3) oVar2.Pe().get(0)).rl(), ((FastPassNonStandardEntitlementV3) oVar.Pe().get(0)).rl())) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                } else {
                    Iterator<P7.e> it6 = myTabContentView.myAdapter.R().iterator();
                    i = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            i = -1;
                            break;
                        }
                        U7.q qVar = (P7.e) it6.next();
                        if ((qVar instanceof U7.q) && C1346t.a(((FastPassStandardEntitlementV2) qVar.Pe().get(0)).rl(), ((FastPassStandardEntitlementV2) ((U7.q) hVarS).Pe().get(0)).rl())) {
                            break;
                        }
                        i++;
                    }
                }
            } else {
                Iterator<P7.e> it7 = myTabContentView.myAdapter.R().iterator();
                i = 0;
                while (true) {
                    if (!it7.hasNext()) {
                        i = -1;
                        break;
                    }
                    R7.h hVar = (P7.e) it7.next();
                    if ((hVar instanceof R7.h) && C1346t.a(hVar.e(), hVarS.e())) {
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                int iQ = myTabContentView.myAdapter.Q() + i + 1;
                myTabContentView.C1(iQ);
                if (!((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getIsReservationExisted()) {
                    p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().V(iQ)}, null, null, 6, null);
                }
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G j8(MyTabContentView myTabContentView, int i, List list, z4 z4Var, Long l) {
        int i2;
        ViewPager viewPagerFindViewById = myTabContentView.findViewById(R.id.ticket_list_view_pager);
        if (viewPagerFindViewById == null || viewPagerFindViewById.getCurrentItem() != i) {
            if ((viewPagerFindViewById != null ? viewPagerFindViewById.getChildCount() : 0) < i) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((z4) it.next()).setVisibility(0);
                }
            } else {
                if (viewPagerFindViewById != null) {
                    i2 = i;
                    viewPagerFindViewById.c(new f(i2, viewPagerFindViewById, z4Var, myTabContentView, list));
                } else {
                    i2 = i;
                }
                if (viewPagerFindViewById != null) {
                    viewPagerFindViewById.setCurrentItem(i2);
                }
            }
        } else {
            l8(z4Var, myTabContentView, list);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G k6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k8(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l8(final z4 z4Var, final MyTabContentView myTabContentView, final List<z4> list) {
        Tb.c<R> cVarF = Tb.c.y(500L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.m8(z4Var, myTabContentView, list, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W0
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.p8(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G m5() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G m6(MyTabContentView myTabContentView, B8.a aVar) {
        p066w8.q<User> userAsyncDispatcher = myTabContentView.getUserAsyncDispatcher();
        Ka.a[] aVarArrA = aVar.a();
        p066w8.q.g(userAsyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q m7(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Bundle bundle) {
        return p079za.w.a(reservationHistoriesResponseV2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G m8(final z4 z4Var, final MyTabContentView myTabContentView, final List list, Long l) {
        if (z4Var != null) {
            z4Var.e(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.G1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return MyTabContentView.n8(this.a, (Animator) obj);
                }
            }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return MyTabContentView.o8(list, z4Var, (Animator) obj);
                }
            });
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n5() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q n7(Ka.p pVar, Object obj, Object obj2) {
        return (p079za.q) pVar.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G n8(MyTabContentView myTabContentView, Animator it) {
        C1346t.f(it, "it");
        TicketListView ticketListView = (TicketListView) myTabContentView.findViewById(R.id.ticket_list_view);
        if (ticketListView != null) {
            ticketListView.I();
        }
        return p079za.G.a;
    }

    public static p079za.G o3(InterfaceC1457a interfaceC1457a) {
        InterfaceC1457a.C0172a.a(interfaceC1457a, null, 1, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o7(p079za.q qVar) {
        return Boolean.valueOf((qVar.c() == null || qVar.d() == null) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o8(List list, z4 z4Var, Animator it) {
        C1346t.f(it, "it");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            z4 z4Var2 = (z4) it2.next();
            if (!C1346t.a(z4Var2, z4Var)) {
                z4Var2.setVisibility(0);
            }
        }
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G p2(MyTabContentView myTabContentView, Context context, Date useDate, int i) {
        ArrayList arrayList;
        io.realm.W wAn;
        C1346t.f(useDate, "useDate");
        ArrayList arrayList2 = new ArrayList();
        TicketGroupV3 ticketGroup = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getTicketGroup();
        if (ticketGroup == null || (wAn = ticketGroup.an()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(C1321q.v(wAn, 10));
            Iterator it = wAn.iterator();
            while (it.hasNext()) {
                arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
            }
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CardView cardViewFindViewWithTag = myTabContentView.findViewWithTag(context.getString(R.string.tag_ticket_card_view, (String) it2.next()));
                if (cardViewFindViewWithTag != null) {
                    arrayList2.add(new m0.d(cardViewFindViewWithTag, cardViewFindViewWithTag.getTransitionName()));
                }
            }
        }
        C1346t.d(context, "null cannot be cast to non-null type android.app.Activity");
        m0.d[] dVarArr = (m0.d[]) arrayList2.toArray(new m0.d[0]);
        androidx.core.app.b bVarA = androidx.core.app.b.a((Activity) context, (m0.d[]) Arrays.copyOf(dVarArr, dVarArr.length));
        C1346t.e(bVarA, "makeSceneTransitionAnimation(...)");
        U7.q1.x(myTabContentView, TicketDetailActivity.Companion.b(TicketDetailActivity.INSTANCE, context, useDate, i, null, 8, null), 1000, bVarA);
        return p079za.G.a;
    }

    private final void p5() {
        v7.f fVar = v7.f.a;
        int i = b.c[fVar.w().ordinal()];
        if (i == 1) {
            Z7(this, null, null, null, 7, null);
        } else if (i == 2) {
            ArrayList<Ka.a<p066w8.h<MyTabContent>>> arrayListG = C1321q.g(getActionCreator().s0());
            String strU = fVar.u();
            if (strU != null) {
                arrayListG.add(getActionCreator().v1(strU));
            }
            Y7(arrayListG, p066w8.u.FULL_SCREEN, "error_tag_request_mobile_order");
        }
        fVar.P0(b8.h.c);
        fVar.N0((String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p6(MyTabContentView myTabContentView, Y8.w wVar) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().M0(((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p7(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p8(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G q3(MyTabContentView myTabContentView, Context context, long j) {
        U7.q1.w(myTabContentView, AvatarSelectActivity.INSTANCE.a(context, j, ta.n.c.b), 1012);
        return p079za.G.a;
    }

    public static p079za.G q4(InterfaceC1457a interfaceC1457a) {
        InterfaceC1457a.C0172a.e(interfaceC1457a, null, 1, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G q7(MyTabContentView myTabContentView, p079za.q qVar) {
        Bundle bundle = (Bundle) qVar.b();
        String string = bundle.getString("key_result_new_reservation_receipt_no");
        String string2 = bundle.getString("key_result_ticket_change_receipt_no");
        String string3 = bundle.getString("key_result_did_cancel");
        if (string != null && string.length() > 0) {
            u8(myTabContentView, string, null, 2, null);
        } else if (string2 != null && string2.length() > 0) {
            p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
            p070x8.N2 actionCreator = myTabContentView.getActionCreator();
            Context context = myTabContentView.getContext();
            C1346t.e(context, "getContext(...)");
            p066w8.q.g(asyncDispatcher, new Ka.a[]{actionCreator.p0(string2, context, ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, p066w8.u.FULL_SCREEN, null, 4, null);
        } else if (string3 != null) {
            p066w8.q<MyTabContent> asyncDispatcher2 = myTabContentView.getAsyncDispatcher();
            p070x8.N2 actionCreator2 = myTabContentView.getActionCreator();
            Context context2 = myTabContentView.getContext();
            C1346t.e(context2, "getContext(...)");
            p066w8.q.g(asyncDispatcher2, new Ka.a[]{actionCreator2.l0(string3, context2, ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())}, p066w8.u.FULL_SCREEN, null, 4, null);
        }
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q8(boolean isLoggedIn) {
        if (!isLoggedIn) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1027));
            return;
        }
        TicketQRScanActivity.Companion companion = TicketQRScanActivity.INSTANCE;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        U7.q1.w(this, TicketQRScanActivity.Companion.b(companion, context, p058ta.f.TICKET_LINK, null, ta.n.c.b, 4, null), 1026);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r5(boolean isLoggedIn, p066w8.u displayType) {
        Date selectedDate = ((MyTabContent) getStoreWrapper().getStore().b()).getSelectedDate();
        p066w8.q<MyTabContent> asyncDispatcher = getAsyncDispatcher();
        p070x8.N2 actionCreator = getActionCreator();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        p066w8.q.g(asyncDispatcher, new Ka.a[]{p070x8.N2.g1(actionCreator, context, isLoggedIn, ((MyTabContent) getStoreWrapper().getStore().b()).getSelectedDate(), false, 8, null), getActionCreator().X0(selectedDate), getActionCreator().M0(selectedDate), getActionCreator().K0(), getActionCreator().E0(selectedDate)}, displayType, null, 4, null);
        if (isLoggedIn) {
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().C0()}, displayType, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r6(MyTabContentView myTabContentView, String str) {
        myTabContentView.myAdapter.Z0(str);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r8(String entitlementId, String nextSelectionTime, Integer requestCode, Boolean isVisibleTitle) {
        MyTabContentView myTabContentView;
        String string;
        X8.a.a.b(new UpdateBottomSheetEvent(p058ta.h.c, 4L));
        if (nextSelectionTime == null) {
            myTabContentView = this;
        } else {
            if (requestCode == null) {
                ShortMessage.Companion.e(ShortMessage.INSTANCE, this, nextSelectionTime, 0, 0, 8, null).Q();
            } else {
                Boolean bool = Boolean.TRUE;
                if (C1346t.a(isVisibleTitle, bool) && requestCode.intValue() == 1015) {
                    string = getContext().getString(R.string.label_fantasy_springs_ticketing_premier_access_snack_bar_title_standby_pass);
                } else if (C1346t.a(isVisibleTitle, bool) && requestCode.intValue() == 1024) {
                    string = getContext().getString(R.string.label_fantasy_springs_ticketing_premier_access_snack_bar_title_premier_access);
                } else {
                    string = requestCode.intValue() == 1036 ? getContext().getString(R.string.label_fantasy_springs_ticketing_premier_access_snack_bar_title_priority_pass) : "";
                }
                C1346t.c(string);
                p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().t1()}, null, null, 6, null);
                if (entitlementId != null) {
                    MyTabContentView myTabContentView2 = this;
                    myTabContentView2.e8(string, nextSelectionTime, entitlementId, requestCode.intValue());
                    myTabContentView = myTabContentView2;
                }
            }
            myTabContentView = this;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(myTabContentView.getActionCreator().B1(entitlementId));
        arrayList.add(myTabContentView.getActionCreator().P0());
        Date selectedDate = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate();
        if (selectedDate != null) {
            arrayList.add(myTabContentView.getActionCreator().X0(selectedDate));
            arrayList.add(myTabContentView.getActionCreator().M0(selectedDate));
        }
        p066w8.q<MyTabContent> asyncDispatcher = myTabContentView.getAsyncDispatcher();
        Ka.a[] aVarArr = (Ka.a[]) arrayList.toArray(new Ka.a[0]);
        p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
        p066w8.q.g(myTabContentView.getUserAsyncDispatcher(), new Ka.a[]{myTabContentView.getUserActions().Y()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().u0()}, null, null, 6, null);
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().C0()}, null, null, 6, null);
        if (entitlementId == null || requestCode == null || requestCode.intValue() != 1046) {
            return;
        }
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().G0(entitlementId)}, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G s2(MyTabContentView myTabContentView, Context context, P7.e reservation) {
        C1346t.f(reservation, "reservation");
        if (reservation instanceof R7.h) {
            U7.q1.w(myTabContentView, WinningEntryRequestDetailActivity.Companion.b(WinningEntryRequestDetailActivity.INSTANCE, context, (R7.h) reservation, false, false, ta.n.e.b, 12, null), 1010);
        } else if (reservation instanceof U7.q) {
            U7.q1.w(myTabContentView, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassStandardEntitlementV2) ((U7.q) reservation).Pe().get(0)).rl(), false, ta.n.e.b, 4, null), 1015);
        } else if (reservation instanceof h8.f) {
            U7.q1.w(myTabContentView, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((PremierAccessEntitlementV2) ((h8.f) reservation).Pe().get(0)).rl(), false, ta.n.e.b, 4, null), 1024);
        } else if (reservation instanceof U7.o) {
            U7.o oVar = (U7.o) reservation;
            if (oVar.b() == O7.p.d) {
                U7.q1.w(myTabContentView, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassNonStandardEntitlementV3) oVar.Pe().get(0)).rl(), false, ta.n.e.b, 4, null), 1036);
            } else if (C1959z.z(oVar)) {
                U7.q1.v(myTabContentView, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassNonStandardEntitlementV3) oVar.Pe().get(0)).rl(), false, ta.n.e.b, 4, null));
            } else if (oVar.b() == O7.p.q) {
                U7.q1.w(myTabContentView, FastPassNonStandardDetailActivity.INSTANCE.b(context, ((FastPassNonStandardEntitlementV3) oVar.Pe().get(0)).rl(), ta.n.e.b), 1046);
            } else {
                U7.q1.v(myTabContentView, FastPassNonStandardDetailActivity.INSTANCE.b(context, ((FastPassNonStandardEntitlementV3) oVar.Pe().get(0)).rl(), ta.n.e.b));
            }
        } else if (reservation instanceof i8.c) {
            U7.q1.w(myTabContentView, FastPassDetailActivity.Companion.b(FastPassDetailActivity.INSTANCE, context, ((FastPassStandardEntitlementV2) ((i8.c) reservation).Pe().get(0)).rl(), false, ta.n.e.b, 4, null), 1036);
        } else if (reservation instanceof b8.i) {
            myTabContentView.h8(myTabContentView, ((b8.i) reservation).a(), ta.n.e.b);
        } else {
            U7.q1.w(myTabContentView, ReservationDetailActivity.INSTANCE.a(context, reservation.getId(), C1911O0.O(reservation), ta.n.e.b), 1010);
        }
        return p079za.G.a;
    }

    private final void s5(boolean shouldScroll) {
        if (shouldScroll) {
            C1(0);
        }
        this.isRefreshing = false;
        getOnFinishRefresh().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean s7(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() != -1);
    }

    static /* synthetic */ void s8(MyTabContentView myTabContentView, String str, String str2, Integer num, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        myTabContentView.r8(str, str2, num, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t5(Intent data) {
        String string;
        Bundle extras = data != null ? data.getExtras() : null;
        if (extras != null ? extras.getBoolean("key_result_did_cancel") : false) {
            W7(p066w8.u.FULL_SCREEN);
            return;
        }
        if (extras == null || (string = extras.getString("key_result_new_reservation_receipt_no")) == null) {
            string = "";
        }
        p066w8.q<MyTabContent> asyncDispatcher = getAsyncDispatcher();
        p070x8.N2 actionCreator = getActionCreator();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        p066w8.q.g(asyncDispatcher, new Ka.a[]{actionCreator.n0(string, context)}, p066w8.u.FULL_SCREEN, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t6(MyTabContentView myTabContentView, Boolean bool) {
        myTabContentView.myAdapter.e1(bool.booleanValue());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t7(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    private final void t8(String receiptNo, List<? extends Ka.a<? extends p066w8.h<MyTabContent>>> preActions) {
        if (receiptNo != null) {
            if (Ua.s.i0(receiptNo)) {
                receiptNo = null;
            }
            if (receiptNo != null) {
                List listE1 = C1321q.e1(preActions);
                listE1.add(getActionCreator().A0(receiptNo));
                listE1.add(getActionCreator().x1(receiptNo));
                p066w8.q<MyTabContent> asyncDispatcher = getAsyncDispatcher();
                Ka.a[] aVarArr = (Ka.a[]) listE1.toArray(new Ka.a[0]);
                Ka.a[] aVarArr2 = (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length);
                p066w8.u uVar = p066w8.u.FULL_SCREEN;
                p066w8.q.g(asyncDispatcher, aVarArr2, uVar, null, 4, null);
                p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().u0()}, uVar, null, 4, null);
                p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().C0()}, uVar, null, 4, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p079za.G u2(MyTabContentView myTabContentView, Context context, C1179i0 c1179i0) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1032));
        } else {
            U7.q1.w(myTabContentView, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, context, O7.y0.b, c1179i0.getSelectedDate(), null, 8, null), 1004);
        }
        return p079za.G.a;
    }

    public static p079za.G u4(final MyTabContentView myTabContentView, final Context context) {
        Z7.g loginSession = ((User) myTabContentView.getUserStoreWrapper().getUserStore().b()).getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1019));
        } else {
            com.android.billingclient.api.b bVar = myTabContentView.billingClient;
            if (bVar == null) {
                C1346t.w("billingClient");
                bVar = null;
            }
            bVar.f(com.android.billingclient.api.r.a().b("inapp").a(), new com.android.billingclient.api.n() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.D1
                public final void a(com.android.billingclient.api.g gVar, List list) {
                    MyTabContentView.e5(this.a, context, gVar, list);
                }
            });
        }
        return p079za.G.a;
    }

    private final void u5(Intent data) {
        Integer num = null;
        String stringExtra = data != null ? data.getStringExtra("key_service_offered_entitlement_id") : null;
        String stringExtra2 = data != null ? data.getStringExtra("key_service_offered_message") : null;
        Boolean boolValueOf = data != null ? Boolean.valueOf(data.getBooleanExtra("key_service_is_visible_snack_bar_title", true)) : null;
        Serializable serializableExtra = data != null ? data.getSerializableExtra("key_service_type") : null;
        M8.d dVar = serializableExtra instanceof M8.d ? (M8.d) serializableExtra : null;
        int i = dVar == null ? -1 : b.d[dVar.ordinal()];
        if (i == 1) {
            num = 1036;
        } else if (i == 2) {
            num = 1015;
        } else if (i == 3) {
            num = 1024;
        }
        r8(stringExtra, stringExtra2, num, boolValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G u7(MyTabContentView myTabContentView, Integer num) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().V(-1)}, null, null, 6, null);
        C1346t.c(num);
        RecyclerView.F fI0 = myTabContentView.i0(num.intValue());
        D d2 = fI0 instanceof D ? (D) fI0 : null;
        if (d2 != null) {
            d2.g();
        }
        return p079za.G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void u8(MyTabContentView myTabContentView, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = C1321q.k();
        }
        myTabContentView.t8(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G v6(final MyTabContentView myTabContentView, p058ta.d dVar) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().h0()}, null, null, 6, null);
        if (C1346t.a(dVar, ta.d.c.a)) {
            PhotoKeyActivity.Companion companion = PhotoKeyActivity.INSTANCE;
            Context context = myTabContentView.getContext();
            C1346t.e(context, "getContext(...)");
            U7.q1.v(myTabContentView, companion.a(context, ta.n.c.b));
        } else if (dVar instanceof p058ta.d.ERROR) {
            Ka.a aVar = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.G0
                @Override // Ka.a
                public final Object invoke() {
                    return MyTabContentView.w6(this.a);
                }
            };
            Context context2 = myTabContentView.getContext();
            C1346t.e(context2, "getContext(...)");
            jp.tokyodisneyresort.portalapp.utils.K.s(context2, ((p058ta.d.ERROR) dVar).getException(), new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I0
                @Override // Ka.a
                public final Object invoke() {
                    return MyTabContentView.x6();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.L.DIALOG, null, false, 96, null);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void v8(Date useDate, List<String> encryptTicketNos) {
        Date dateJ = C1940p.j(new Date());
        Date dateJ2 = C1940p.j(useDate);
        if (dateJ2.before(dateJ)) {
            dateJ2 = dateJ;
        }
        Date selectedDate = ((MyTabContent) getStoreWrapper().getStore().b()).getSelectedDate();
        boolean zL = selectedDate != null ? C1940p.l(selectedDate, dateJ2) : false;
        boolean zContains = ((MyTabContent) getStoreWrapper().getStore().b()).s().contains(dateJ2);
        ArrayList arrayListG = C1321q.g(getActionCreator().F1(new p079za.q<>(dateJ2, encryptTicketNos)), getActionCreator().H1(true));
        if (C1940p.l(dateJ, dateJ2)) {
            arrayListG.add(getActionCreator().M0(dateJ));
        }
        if (zL) {
            arrayListG.add(getActionCreator().X0(useDate));
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().u0()}, null, null, 6, null);
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().C0()}, null, null, 6, null);
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().w0()}, null, null, 6, null);
        } else if (zContains) {
            arrayListG.add(getActionCreator().m1(dateJ2));
            arrayListG.add(getActionCreator().P0());
        } else {
            arrayListG.add(getActionCreator().P0());
            arrayListG.add(getActionCreator().m1(dateJ2));
        }
        p066w8.q<MyTabContent> asyncDispatcher = getAsyncDispatcher();
        Ka.a[] aVarArr = (Ka.a[]) arrayListG.toArray(new Ka.a[0]);
        p066w8.q.g(asyncDispatcher, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G w6(MyTabContentView myTabContentView) {
        p066w8.q.g(myTabContentView.getAsyncDispatcher(), new Ka.a[]{myTabContentView.getActionCreator().D1()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w7(NoticeSmartKeyData noticeSmartKeyData) {
        return Boolean.valueOf(noticeSmartKeyData != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean x5(List list) {
        C1346t.c(list);
        return Boolean.valueOf(!list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x6() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean x7(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    public static p079za.G y2(MyTabContentView myTabContentView, Context context, C1178i.a build) {
        C1346t.f(build, "$this$build");
        List<Date> listS = ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).s();
        ArrayList arrayList = new ArrayList(C1321q.v(listS, 10));
        for (Date date : listS) {
            String string = context.getString(R.string.label_date_select_menu_date_format);
            C1346t.e(string, "getString(...)");
            arrayList.add(jp.tokyodisneyresort.portalapp.utils.M.a(date, string));
        }
        build.c(arrayList);
        build.b(Integer.valueOf(C1321q.q0(listS, ((MyTabContent) myTabContentView.getStoreWrapper().getStore().b()).getSelectedDate())));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean y5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y6(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G y7(MyTabContentView myTabContentView, NoticeSmartKeyData noticeSmartKeyData) {
        Context context = myTabContentView.getContext();
        C1346t.e(context, "getContext(...)");
        jp.tokyodisneyresort.portalapp.utils.u0.i(context, noticeSmartKeyData.a(), noticeSmartKeyData.b());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G z5(final MyTabContentView myTabContentView, final List list) {
        X8.a.a.b(new UpdateBottomSheetEvent(p058ta.h.c, 4L));
        Tb.c<R> cVarF = Tb.c.y(1000L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.x0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.A5(list, myTabContentView, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y0
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.B5(lVar, obj);
            }
        });
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G z6(MyTabContentView myTabContentView, PartyGroup partyGroup) {
        myTabContentView.myAdapter.z0(partyGroup);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z7(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final void V7() {
        this.myAdapter.v0();
    }

    public final void W7(p066w8.u displayType) {
        C1346t.f(displayType, "displayType");
        Z7.g loginSession = ((User) getUserStoreWrapper().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        if (zF) {
            p066w8.q.g(getUserAsyncDispatcher(), new Ka.a[]{getUserActions().H()}, null, null, 6, null);
        }
        r5(zF, displayType);
        if (displayType != p066w8.u.NONE) {
            final boolean z = displayType == p066w8.u.FLOATING_BUTTON;
            Ka.l<Ka.a<p079za.G>, p079za.G> onScheduleRefreshCompletion = getOnScheduleRefreshCompletion();
            if (onScheduleRefreshCompletion != null) {
                onScheduleRefreshCompletion.invoke(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.v0
                    @Override // Ka.a
                    public final Object invoke() {
                        return MyTabContentView.X7(this.a, z);
                    }
                });
            }
        }
    }

    public final void a8() {
        this.myAdapter.w0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042o9.V1
    public void d(boolean isNeedsForceRefresh) {
        C1277e c1277e = C1277e.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        c1277e.k(context);
        if (isNeedsForceRefresh) {
            W7(p066w8.u.NONE);
        } else {
            this.myAdapter.u0();
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().K0()}, null, null, 6, null);
            p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().V0()}, null, null, 6, null);
            X8.a.a.b(new Y8.H());
        }
        getGaTracker().w1("Tab_My");
        w7.d dVar = w7.d.a;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        dVar.k(context2, w7.b.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void e() {
        this.isRefreshing = true;
        C1277e c1277e = C1277e.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        c1277e.k(context);
        W7(p066w8.u.FLOATING_BUTTON);
    }

    public final p070x8.N2 getActionCreator() {
        p070x8.N2 n2 = this.actionCreator;
        if (n2 != null) {
            return n2;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.q<MyTabContent> getAsyncDispatcher() {
        p066w8.q<MyTabContent> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public Ka.a<p079za.G> getCallbackNoUseBluetooth() {
        return this.callbackNoUseBluetooth;
    }

    public Ka.a<p079za.G> getCallbackRequestBluetooth() {
        return this.callbackRequestBluetooth;
    }

    public final w7.U getGaTracker() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper getLocationWrapper() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationWrapper");
        return null;
    }

    public Ka.a<p079za.G> getOnFinishRefresh() {
        return this.onFinishRefresh;
    }

    public Ka.l<Ka.a<p079za.G>, p079za.G> getOnRefreshScreenCompleted() {
        return this.onRefreshScreenCompleted;
    }

    public Ka.a<p079za.G> getOnRetryRefresh() {
        return this.onRetryRefresh;
    }

    public Ka.l<Ka.a<p079za.G>, p079za.G> getOnScheduleRefreshCompletion() {
        return this.onScheduleRefreshCompletion;
    }

    public Ka.a<p079za.G> getRequestBluetoothPermissions() {
        return this.requestBluetoothPermissions;
    }

    public final MyTabContentStoreWrapper getStoreWrapper() {
        MyTabContentStoreWrapper myTabContentStoreWrapper = this.storeWrapper;
        if (myTabContentStoreWrapper != null) {
            return myTabContentStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    public final p070x8.o4 getUserActions() {
        p070x8.o4 o4Var = this.userActions;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActions");
        return null;
    }

    public final p066w8.q<User> getUserAsyncDispatcher() {
        p066w8.q<User> qVar = this.userAsyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("userAsyncDispatcher");
        return null;
    }

    public final UserStoreWrapper getUserStoreWrapper() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    public void h8(View view, String str, p058ta.n nVar) {
        InterfaceC1272b0.a.b(this, view, str, nVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void l0(Fragment fragment, O7.y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.c(this, fragment, y0Var, str, str2, nVar);
    }

    public boolean o5(Context context) {
        return k9.b.a.b(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ic.b bVar = null;
        U7.M.i(this, false, 1, null);
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C1936n.f(context, this);
        ic.b bVar2 = new ic.b();
        this.compositeSubscription = bVar2;
        Tb.c<R> cVarF = getUserStoreWrapper().getUserStore().d.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.l0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.a7(this.a, (UserInfoRealmObject) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H0
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.b7(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar2, hVarV);
        ic.b bVar3 = this.compositeSubscription;
        if (bVar3 == null) {
            C1346t.w("compositeSubscription");
            bVar3 = null;
        }
        hc.a<Z7.g> aVar = getUserStoreWrapper().getUserStore().c;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.c7((Z7.g) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.j(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.d7(lVar2, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.e7(this.a, (Z7.g) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.A2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.f7(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar3, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = getStoreWrapper().getStore().d.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.g7(this.a, (TicketGroupV3) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.h7(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C1346t.w("compositeSubscription");
            bVar5 = null;
        }
        Tb.c<R> cVarF4 = getStoreWrapper().getStore().c.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar5 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.i7(this.a, (List) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.l7(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C1346t.w("compositeSubscription");
            bVar6 = null;
        }
        hc.a<ReservationHistoriesResponseV2> aVar2 = getStoreWrapper().getStore().t;
        hc.a<Bundle> aVar3 = getStoreWrapper().getStore().u;
        final Ka.p pVar = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MyTabContentView.m7((ReservationHistoriesResponseV2) obj, (Bundle) obj2);
            }
        };
        Tb.c cVarC = Tb.c.c(aVar2, aVar3, new Xb.e() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y1
            @Override // Xb.e
            public final Object b(Object obj, Object obj2) {
                return MyTabContentView.n7(pVar, obj, obj2);
            }
        });
        final Ka.l lVar6 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.o7((p079za.q) obj);
            }
        };
        Tb.c cVarF5 = cVarC.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.u2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.p7(lVar6, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar7 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.F2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.q7(this.a, (p079za.q) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.r7(lVar7, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.compositeSubscription;
        if (bVar7 == null) {
            C1346t.w("compositeSubscription");
            bVar7 = null;
        }
        hc.a<Integer> aVar4 = getStoreWrapper().getStore().l;
        final Ka.l lVar8 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.s7((Integer) obj);
            }
        };
        Tb.c<R> cVarF6 = aVar4.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m3
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.t7(lVar8, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar9 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.x3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.u7(this.a, (Integer) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w0
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.v7(lVar9, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar7, hVarV6);
        ic.b bVar8 = this.compositeSubscription;
        if (bVar8 == null) {
            C1346t.w("compositeSubscription");
            bVar8 = null;
        }
        hc.a<NoticeSmartKeyData> aVar5 = getStoreWrapper().getStore().s;
        final Ka.l lVar10 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.w7((NoticeSmartKeyData) obj);
            }
        };
        Tb.c<R> cVarF7 = aVar5.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d1
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.x7(lVar10, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar11 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.y7(this.a, (NoticeSmartKeyData) obj);
            }
        };
        Tb.h hVarV7 = cVarF7.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.z1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.z7(lVar11, obj);
            }
        });
        C1346t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVar8, hVarV7);
        ic.b bVar9 = this.compositeSubscription;
        if (bVar9 == null) {
            C1346t.w("compositeSubscription");
            bVar9 = null;
        }
        Tb.c<R> cVarF8 = getStoreWrapper().getStore().o.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar12 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.A7(this.a, (List) obj);
            }
        };
        Tb.h hVarV8 = cVarF8.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.B7(lVar12, obj);
            }
        });
        C1346t.e(hVarV8, "subscribe(...)");
        dc.b.a(bVar9, hVarV8);
        ic.b bVar10 = this.compositeSubscription;
        if (bVar10 == null) {
            C1346t.w("compositeSubscription");
            bVar10 = null;
        }
        Tb.c<R> cVarF9 = getStoreWrapper().getStore().e.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar13 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.C7(this.a, (Date) obj);
            }
        };
        Tb.h hVarV9 = cVarF9.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.D7(lVar13, obj);
            }
        });
        C1346t.e(hVarV9, "subscribe(...)");
        dc.b.a(bVar10, hVarV9);
        ic.b bVar11 = this.compositeSubscription;
        if (bVar11 == null) {
            C1346t.w("compositeSubscription");
            bVar11 = null;
        }
        Tb.c<R> cVarF10 = getStoreWrapper().getStore().f.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar14 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.E7(this.a, (List) obj);
            }
        };
        Tb.h hVarV10 = cVarF10.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.F7(lVar14, obj);
            }
        });
        C1346t.e(hVarV10, "subscribe(...)");
        dc.b.a(bVar11, hVarV10);
        ic.b bVar12 = this.compositeSubscription;
        if (bVar12 == null) {
            C1346t.w("compositeSubscription");
            bVar12 = null;
        }
        X8.a aVar6 = X8.a.a;
        Tb.c cVarF11 = aVar6.a(ActivityResultEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar15 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.R1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.G7(this.a, (ActivityResultEvent) obj);
            }
        };
        Tb.h hVarV11 = cVarF11.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.H7(lVar15, obj);
            }
        });
        C1346t.e(hVarV11, "subscribe(...)");
        dc.b.a(bVar12, hVarV11);
        ic.b bVar13 = this.compositeSubscription;
        if (bVar13 == null) {
            C1346t.w("compositeSubscription");
            bVar13 = null;
        }
        Tb.c cVarF12 = aVar6.a(ActivityReenterEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar16 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.I7(this.a, (ActivityReenterEvent) obj);
            }
        };
        Tb.h hVarV12 = cVarF12.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.J7(lVar16, obj);
            }
        });
        C1346t.e(hVarV12, "subscribe(...)");
        dc.b.a(bVar13, hVarV12);
        ic.b bVar14 = this.compositeSubscription;
        if (bVar14 == null) {
            C1346t.w("compositeSubscription");
            bVar14 = null;
        }
        Tb.c cVarF13 = aVar6.a(C0578d.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar17 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.K7(this.a, (C0578d) obj);
            }
        };
        Tb.h hVarV13 = cVarF13.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.M7(lVar17, obj);
            }
        });
        C1346t.e(hVarV13, "subscribe(...)");
        dc.b.a(bVar14, hVarV13);
        ic.b bVar15 = this.compositeSubscription;
        if (bVar15 == null) {
            C1346t.w("compositeSubscription");
            bVar15 = null;
        }
        Tb.c cVarF14 = aVar6.a(C0581g.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar18 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.N7(this.a, (C0581g) obj);
            }
        };
        Tb.h hVarV14 = cVarF14.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z1
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.O7(lVar18, obj);
            }
        });
        C1346t.e(hVarV14, "subscribe(...)");
        dc.b.a(bVar15, hVarV14);
        ic.b bVar16 = this.compositeSubscription;
        if (bVar16 == null) {
            C1346t.w("compositeSubscription");
            bVar16 = null;
        }
        Tb.c cVarF15 = aVar6.a(ShowToastEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar19 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.P7(this.a, (ShowToastEvent) obj);
            }
        };
        Tb.h hVarV15 = cVarF15.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.Q7(lVar19, obj);
            }
        });
        C1346t.e(hVarV15, "subscribe(...)");
        dc.b.a(bVar16, hVarV15);
        ic.b bVar17 = this.compositeSubscription;
        if (bVar17 == null) {
            C1346t.w("compositeSubscription");
            bVar17 = null;
        }
        hc.a<PartyGroup> invitedExperienceShareGroup = getStoreWrapper().getStore().z;
        C1346t.e(invitedExperienceShareGroup, "invitedExperienceShareGroup");
        Tb.c cVarF16 = dc.a.a(invitedExperienceShareGroup).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar20 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.R7(this.a, (PartyGroup) obj);
            }
        };
        Tb.h hVarV16 = cVarF16.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.w5(lVar20, obj);
            }
        });
        C1346t.e(hVarV16, "subscribe(...)");
        dc.b.a(bVar17, hVarV16);
        ic.b bVar18 = this.compositeSubscription;
        if (bVar18 == null) {
            C1346t.w("compositeSubscription");
            bVar18 = null;
        }
        hc.a<List<? extends P7.e>> aVar7 = getStoreWrapper().getStore().k;
        final Ka.l lVar21 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.x5((List) obj);
            }
        };
        Tb.c<R> cVarF17 = aVar7.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.y5(lVar21, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar22 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.z5(this.a, (List) obj);
            }
        };
        Tb.h hVarV17 = cVarF17.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.i2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.C5(lVar22, obj);
            }
        });
        C1346t.e(hVarV17, "subscribe(...)");
        dc.b.a(bVar18, hVarV17);
        ic.b bVar19 = this.compositeSubscription;
        if (bVar19 == null) {
            C1346t.w("compositeSubscription");
            bVar19 = null;
        }
        Tb.c cVarF18 = aVar6.a(TicketViewGenerateEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar23 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.D5(this.a, (TicketViewGenerateEvent) obj);
            }
        };
        Tb.h hVarV18 = cVarF18.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.l2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.E5(lVar23, obj);
            }
        });
        C1346t.e(hVarV18, "subscribe(...)");
        dc.b.a(bVar19, hVarV18);
        ic.b bVar20 = this.compositeSubscription;
        if (bVar20 == null) {
            C1346t.w("compositeSubscription");
            bVar20 = null;
        }
        Tb.c cVarF19 = aVar6.a(Y8.H.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar24 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.F5(this.a, (Y8.H) obj);
            }
        };
        Tb.h hVarV19 = cVarF19.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.n2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.G5(lVar24, obj);
            }
        });
        C1346t.e(hVarV19, "subscribe(...)");
        dc.b.a(bVar20, hVarV19);
        ic.b bVar21 = this.compositeSubscription;
        if (bVar21 == null) {
            C1346t.w("compositeSubscription");
            bVar21 = null;
        }
        hc.a<List<? extends p058ta.l>> aVar8 = getStoreWrapper().getStore().g;
        final Ka.l lVar25 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.H5((List) obj);
            }
        };
        Tb.c<R> cVarF20 = aVar8.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.q2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.I5(lVar25, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar26 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.r2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.J5(this.a, (List) obj);
            }
        };
        Tb.h hVarV20 = cVarF20.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.K5(lVar26, obj);
            }
        });
        C1346t.e(hVarV20, "subscribe(...)");
        dc.b.a(bVar21, hVarV20);
        ic.b bVar22 = this.compositeSubscription;
        if (bVar22 == null) {
            C1346t.w("compositeSubscription");
            bVar22 = null;
        }
        Tb.c<R> cVarF21 = getStoreWrapper().getStore().h.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar27 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.t2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.L5(this.a, (List) obj);
            }
        };
        Tb.h hVarV21 = cVarF21.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.v2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.M5(lVar27, obj);
            }
        });
        C1346t.e(hVarV21, "subscribe(...)");
        dc.b.a(bVar22, hVarV21);
        ic.b bVar23 = this.compositeSubscription;
        if (bVar23 == null) {
            C1346t.w("compositeSubscription");
            bVar23 = null;
        }
        Tb.c<R> cVarF22 = getStoreWrapper().getStore().A.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar28 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.N5(this.a, (SpotlightResponse) obj);
            }
        };
        Tb.h hVarV22 = cVarF22.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.x2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.O5(lVar28, obj);
            }
        });
        C1346t.e(hVarV22, "subscribe(...)");
        dc.b.a(bVar23, hVarV22);
        ic.b bVar24 = this.compositeSubscription;
        if (bVar24 == null) {
            C1346t.w("compositeSubscription");
            bVar24 = null;
        }
        Tb.c<R> cVarF23 = getStoreWrapper().getStore().b.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar29 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.P5(this.a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV23 = cVarF23.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.z2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.S5(lVar29, obj);
            }
        });
        C1346t.e(hVarV23, "subscribe(...)");
        dc.b.a(bVar24, hVarV23);
        ic.b bVar25 = this.compositeSubscription;
        if (bVar25 == null) {
            C1346t.w("compositeSubscription");
            bVar25 = null;
        }
        hc.a<B8.a<MyTabContent>> aVar9 = getStoreWrapper().getStore().j;
        final Ka.l lVar30 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.B2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.T5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF24 = aVar9.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.C2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.U5(lVar30, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar31 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.D2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.V5(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV24 = cVarF24.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.E2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.f6(lVar31, obj);
            }
        });
        C1346t.e(hVarV24, "subscribe(...)");
        dc.b.a(bVar25, hVarV24);
        ic.b bVar26 = this.compositeSubscription;
        if (bVar26 == null) {
            C1346t.w("compositeSubscription");
            bVar26 = null;
        }
        hc.a<B8.a<User>> aVar10 = getUserStoreWrapper().getUserStore().g;
        final Ka.l lVar32 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.G2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.g6(this.a, (B8.a) obj);
            }
        };
        Tb.c<R> cVarF25 = aVar10.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H2
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.h6(lVar32, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar33 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.i6(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV25 = cVarF25.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.o6(lVar33, obj);
            }
        });
        C1346t.e(hVarV25, "subscribe(...)");
        dc.b.a(bVar26, hVarV25);
        ic.b bVar27 = this.compositeSubscription;
        if (bVar27 == null) {
            C1346t.w("compositeSubscription");
            bVar27 = null;
        }
        Tb.c cVarF26 = aVar6.a(Y8.w.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar34 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.p6(this.a, (Y8.w) obj);
            }
        };
        Tb.h hVarV26 = cVarF26.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.q6(lVar34, obj);
            }
        });
        C1346t.e(hVarV26, "subscribe(...)");
        dc.b.a(bVar27, hVarV26);
        ic.b bVar28 = this.compositeSubscription;
        if (bVar28 == null) {
            C1346t.w("compositeSubscription");
            bVar28 = null;
        }
        Tb.c<R> cVarF27 = getStoreWrapper().getStore().p.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar35 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.r6(this.a, (String) obj);
            }
        };
        Tb.h hVarV27 = cVarF27.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.s6(lVar35, obj);
            }
        });
        C1346t.e(hVarV27, "subscribe(...)");
        dc.b.a(bVar28, hVarV27);
        ic.b bVar29 = this.compositeSubscription;
        if (bVar29 == null) {
            C1346t.w("compositeSubscription");
            bVar29 = null;
        }
        Tb.c<R> cVarF28 = getStoreWrapper().getStore().q.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar36 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.t6(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV28 = cVarF28.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.R2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.u6(lVar36, obj);
            }
        });
        C1346t.e(hVarV28, "subscribe(...)");
        dc.b.a(bVar29, hVarV28);
        ic.b bVar30 = this.compositeSubscription;
        if (bVar30 == null) {
            C1346t.w("compositeSubscription");
            bVar30 = null;
        }
        Tb.c<R> cVarF29 = getStoreWrapper().getStore().r.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar37 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.v6(this.a, (p058ta.d) obj);
            }
        };
        Tb.h hVarV29 = cVarF29.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.y6(lVar37, obj);
            }
        });
        C1346t.e(hVarV29, "subscribe(...)");
        dc.b.a(bVar30, hVarV29);
        ic.b bVar31 = this.compositeSubscription;
        if (bVar31 == null) {
            C1346t.w("compositeSubscription");
            bVar31 = null;
        }
        Tb.c<R> cVarF30 = getStoreWrapper().getStore().y.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar38 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.z6(this.a, (PartyGroup) obj);
            }
        };
        Tb.h hVarV30 = cVarF30.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.A6(lVar38, obj);
            }
        });
        C1346t.e(hVarV30, "subscribe(...)");
        dc.b.a(bVar31, hVarV30);
        ic.b bVar32 = this.compositeSubscription;
        if (bVar32 == null) {
            C1346t.w("compositeSubscription");
            bVar32 = null;
        }
        Tb.c<R> cVarF31 = getStoreWrapper().getStore().B.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        C1346t.e(cVarF31, "compose(...)");
        Tb.c cVarA = dc.a.a(cVarF31);
        final Ka.l lVar39 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.B6(this.a, (PhotoPendingPurchaseData) obj);
            }
        };
        Tb.h hVarV31 = cVarA.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X2
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.E6(lVar39, obj);
            }
        });
        C1346t.e(hVarV31, "subscribe(...)");
        dc.b.a(bVar32, hVarV31);
        ic.b bVar33 = this.compositeSubscription;
        if (bVar33 == null) {
            C1346t.w("compositeSubscription");
            bVar33 = null;
        }
        Tb.c<R> cVarF32 = getStoreWrapper().getStore().C.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        C1346t.e(cVarF32, "compose(...)");
        Tb.c cVarA2 = dc.a.a(cVarF32);
        final Ka.l lVar40 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.F6(this.a, (String) obj);
            }
        };
        Tb.h hVarV32 = cVarA2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.H6(lVar40, obj);
            }
        });
        C1346t.e(hVarV32, "subscribe(...)");
        dc.b.a(bVar33, hVarV32);
        ic.b bVar34 = this.compositeSubscription;
        if (bVar34 == null) {
            C1346t.w("compositeSubscription");
            bVar34 = null;
        }
        Tb.c cVarF33 = aVar6.a(Y8.t.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar41 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.I6(this.a, (Y8.t) obj);
            }
        };
        Tb.h hVarV33 = cVarF33.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.J6(lVar41, obj);
            }
        });
        C1346t.e(hVarV33, "subscribe(...)");
        dc.b.a(bVar34, hVarV33);
        ic.b bVar35 = this.compositeSubscription;
        if (bVar35 == null) {
            C1346t.w("compositeSubscription");
            bVar35 = null;
        }
        Tb.c cVarF34 = aVar6.a(DeepLinkStartServiceResultEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar42 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.K6(this.a, (DeepLinkStartServiceResultEvent) obj);
            }
        };
        Tb.h hVarV34 = cVarF34.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.L6(lVar42, obj);
            }
        });
        C1346t.e(hVarV34, "subscribe(...)");
        dc.b.a(bVar35, hVarV34);
        ic.b bVar36 = this.compositeSubscription;
        if (bVar36 == null) {
            C1346t.w("compositeSubscription");
            bVar36 = null;
        }
        Tb.c<R> cVarF35 = getUserStoreWrapper().getUserStore().n.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar43 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.M6(this.a, (List) obj);
            }
        };
        Tb.h hVarV35 = cVarF35.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.N6(lVar43, obj);
            }
        });
        C1346t.e(hVarV35, "subscribe(...)");
        dc.b.a(bVar36, hVarV35);
        this.myAdapter.y0(((User) getUserStoreWrapper().getUserStore().b()).c());
        ic.b bVar37 = this.compositeSubscription;
        if (bVar37 == null) {
            C1346t.w("compositeSubscription");
            bVar37 = null;
        }
        hc.a<Boolean> aVar11 = getStoreWrapper().getStore().D;
        final Ka.l lVar44 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.i3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.O6((Boolean) obj);
            }
        };
        Tb.c<R> cVarF36 = aVar11.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j3
            @Override // Xb.d
            public final Object a(Object obj) {
                return MyTabContentView.P6(lVar44, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar45 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.l3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.Q6(this.a, (Boolean) obj);
            }
        };
        Tb.h hVarV36 = cVarF36.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.n3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.R6(lVar45, obj);
            }
        });
        C1346t.e(hVarV36, "subscribe(...)");
        dc.b.a(bVar37, hVarV36);
        ic.b bVar38 = this.compositeSubscription;
        if (bVar38 == null) {
            C1346t.w("compositeSubscription");
            bVar38 = null;
        }
        Tb.c cVarF37 = aVar6.a(Y8.I.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar46 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.S6(this.a, (Y8.I) obj);
            }
        };
        Tb.h hVarV37 = cVarF37.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.T6(lVar46, obj);
            }
        });
        C1346t.e(hVarV37, "subscribe(...)");
        dc.b.a(bVar38, hVarV37);
        ic.b bVar39 = this.compositeSubscription;
        if (bVar39 == null) {
            C1346t.w("compositeSubscription");
            bVar39 = null;
        }
        Tb.c cVarF38 = aVar6.a(Y8.q.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar47 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.q3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.U6(this.a, (Y8.q) obj);
            }
        };
        Tb.h hVarV38 = cVarF38.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.r3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.V6(lVar47, obj);
            }
        });
        C1346t.e(hVarV38, "subscribe(...)");
        dc.b.a(bVar39, hVarV38);
        ic.b bVar40 = this.compositeSubscription;
        if (bVar40 == null) {
            C1346t.w("compositeSubscription");
            bVar40 = null;
        }
        Tb.c cVarF39 = aVar6.a(ExperienceShareGroupInvitedManuallyEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar48 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.W6(this.a, (ExperienceShareGroupInvitedManuallyEvent) obj);
            }
        };
        Tb.h hVarV39 = cVarF39.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.t3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.X6(lVar48, obj);
            }
        });
        C1346t.e(hVarV39, "subscribe(...)");
        dc.b.a(bVar40, hVarV39);
        ic.b bVar41 = this.compositeSubscription;
        if (bVar41 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar = bVar41;
        }
        Tb.c<R> cVarF40 = getStoreWrapper().getStore().E.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar49 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.u3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.Y6(this.a, (U7.o) obj);
            }
        };
        Tb.h hVarV40 = cVarF40.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.v3
            @Override // Xb.b
            public final void a(Object obj) {
                MyTabContentView.Z6(lVar49, obj);
            }
        });
        C1346t.e(hVarV40, "subscribe(...)");
        dc.b.a(bVar, hVarV40);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_CREATE)
    public final void onCreate() {
        this.billingServiceReconnectHandler = new Handler(Looper.getMainLooper());
        com.android.billingclient.api.b bVarA = com.android.billingclient.api.b.d(getContext()).c(com.android.billingclient.api.k.c().b().a()).b().d(new com.android.billingclient.api.o() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m0
            public final void a(com.android.billingclient.api.g gVar, List list) {
                MyTabContentView.S7(gVar, list);
            }
        }).a();
        this.billingClient = bVarA;
        if (bVarA == null) {
            C1346t.w("billingClient");
            bVarA = null;
        }
        bVarA.g(this.billingClientStateListener);
    }

    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_DESTROY)
    public final void onDestroy() {
        Handler handler = this.billingServiceReconnectHandler;
        com.android.billingclient.api.b bVar = null;
        if (handler == null) {
            C1346t.w("billingServiceReconnectHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        com.android.billingclient.api.b bVar2 = this.billingClient;
        if (bVar2 == null) {
            C1346t.w("billingClient");
        } else {
            bVar = bVar2;
        }
        bVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C1936n.y(context, this);
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        super.onDetachedFromWindow();
    }

    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_RESUME)
    public final void onResume() {
        this.myAdapter.u0();
        p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().K0()}, null, null, 6, null);
        p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().I0()}, null, null, 6, null);
        v7.f fVar = v7.f.a;
        if (!fVar.f0()) {
            X8.a.a.b(new Y8.H());
        }
        fVar.k1(false);
        p5();
    }

    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_STOP)
    public final void onStop() {
        this.myAdapter.v0();
    }

    public L8.Y q5(Context context) {
        return k9.b.a.c(this, context);
    }

    public final void setActionCreator(p070x8.N2 n2) {
        C1346t.f(n2, "<set-?>");
        this.actionCreator = n2;
    }

    public final void setAsyncDispatcher(p066w8.q<MyTabContent> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.asyncDispatcher = qVar;
    }

    public void setCallbackNoUseBluetooth(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.callbackNoUseBluetooth = aVar;
    }

    public void setCallbackRequestBluetooth(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.callbackRequestBluetooth = aVar;
    }

    public final void setGaTracker(w7.U u) {
        C1346t.f(u, "<set-?>");
        this.gaTracker = u;
    }

    public final void setLocationWrapper(LocationStoreWrapper locationStoreWrapper) {
        C1346t.f(locationStoreWrapper, "<set-?>");
        this.locationWrapper = locationStoreWrapper;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void setOnFinishRefresh(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onFinishRefresh = aVar;
    }

    public void setOnRefreshScreenCompleted(Ka.l<? super Ka.a<p079za.G>, p079za.G> lVar) {
        this.onRefreshScreenCompleted = lVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void setOnRetryRefresh(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRetryRefresh = aVar;
    }

    public void setOnScheduleRefreshCompletion(Ka.l<? super Ka.a<p079za.G>, p079za.G> lVar) {
        this.onScheduleRefreshCompletion = lVar;
    }

    public void setRequestBluetoothPermissions(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestBluetoothPermissions = aVar;
    }

    public final void setStoreWrapper(MyTabContentStoreWrapper myTabContentStoreWrapper) {
        C1346t.f(myTabContentStoreWrapper, "<set-?>");
        this.storeWrapper = myTabContentStoreWrapper;
    }

    public final void setUserActions(p070x8.o4 o4Var) {
        C1346t.f(o4Var, "<set-?>");
        this.userActions = o4Var;
    }

    public final void setUserAsyncDispatcher(p066w8.q<User> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.userAsyncDispatcher = qVar;
    }

    public final void setUserStoreWrapper(UserStoreWrapper userStoreWrapper) {
        C1346t.f(userStoreWrapper, "<set-?>");
        this.userStoreWrapper = userStoreWrapper;
    }

    public boolean v5(Context context) {
        return k9.b.a.e(this, context);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void z0(Activity activity, O7.y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.a(this, activity, y0Var, str, str2, nVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MyTabContentView(final Context context, AttributeSet attributeSet, int i, final InterfaceC1457a contentSelectListener) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.onFinishRefresh = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.T7();
            }
        };
        this.onRetryRefresh = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.j1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.U7();
            }
        };
        this.callbackRequestBluetooth = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.t1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.n5();
            }
        };
        this.requestBluetoothPermissions = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.u1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.b8();
            }
        };
        this.callbackNoUseBluetooth = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.v1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.m5();
            }
        };
        this.reconnectMilliseconds = 1000L;
        this.billingClientStateListener = new c();
        this.latestPurchaseToken = "";
        y7.a.a.a(context).c(new jp.tokyodisneyresort.portalapp.di.modules.o3()).a(this);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setHasFixedSize(true);
        setClipChildren(false);
        setClipToPadding(false);
        final C1179i0 c1179i0 = new C1179i0(context);
        c1179i0.E0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.d4(this.a, context);
            }
        });
        c1179i0.X0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.x1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.F2(context, this);
            }
        });
        c1179i0.C0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.q3(this.a, context, ((Long) obj).longValue());
            }
        });
        c1179i0.R0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.A1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.s2(this.a, context, (P7.e) obj);
            }
        });
        c1179i0.Q0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.B1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.J3(this.a, context, (P7.e) obj);
            }
        });
        c1179i0.U0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y0
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.V4(this.a);
            }
        });
        c1179i0.V0(new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MyTabContentView.p2(this.a, context, (Date) obj, ((Integer) obj2).intValue());
            }
        });
        c1179i0.O0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.W2(contentSelectListener);
            }
        });
        c1179i0.H0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.q4(contentSelectListener);
            }
        });
        c1179i0.F0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.o3(contentSelectListener);
            }
        });
        c1179i0.N0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.E4(contentSelectListener);
            }
        });
        c1179i0.J0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.g3(contentSelectListener);
            }
        });
        c1179i0.T0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.W4(this.a, context, (Spotlight) obj);
            }
        });
        c1179i0.D0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MyTabContentView.O4(this.a, context, (O7.i) obj);
            }
        });
        c1179i0.P0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.i1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.M3(this.a, context, c1179i0);
            }
        });
        c1179i0.S0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.k1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.R4(this.a, context, c1179i0);
            }
        });
        c1179i0.I0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.l1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.L2(this.a, context, c1179i0);
            }
        });
        c1179i0.Y0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.m1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.Q3(this.a, context, c1179i0);
            }
        });
        c1179i0.W0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.n1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.u2(this.a, context, c1179i0);
            }
        });
        c1179i0.L0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.J2(this.a);
            }
        });
        c1179i0.M0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.q1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.A4(this.a, context);
            }
        });
        c1179i0.K0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.r1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.u4(this.a, context);
            }
        });
        c1179i0.G0(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s1
            @Override // Ka.a
            public final Object invoke() {
                return MyTabContentView.N2(this.a, context, c1179i0);
            }
        });
        this.myAdapter = c1179i0;
        setAdapter(c1179i0);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/MyTabContentView$f", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements ViewPager.j {
        final /* synthetic */ int a;
        final /* synthetic */ ViewPager b;
        final /* synthetic */ z4 c;
        final /* synthetic */ MyTabContentView d;
        final /* synthetic */ List e;

        public f(int i, ViewPager viewPager, z4 z4Var, MyTabContentView myTabContentView, List list) {
            this.a = i;
            this.b = viewPager;
            this.c = z4Var;
            this.d = myTabContentView;
            this.e = list;
        }

        public void f(int position) {
            if (position == this.a) {
                this.b.I(this);
                MyTabContentView.l8(this.c, this.d, this.e);
            }
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    public static /* synthetic */ void getAsyncDispatcher$annotations() {
    }

    public static /* synthetic */ void getUserAsyncDispatcher$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O6(Boolean bool) {
        return bool;
    }
}
