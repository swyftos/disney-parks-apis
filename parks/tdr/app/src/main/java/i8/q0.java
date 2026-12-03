package I8;

import D8.BaseFastPassState;
import D8.LocationState;
import D8.User;
import O7.y0;
import U7.C1936n;
import U7.C1952v;
import U7.C1959z;
import U7.C1960z0;
import U7.l1;
import Y8.AbstractC0579e;
import Y8.ExperienceShareMessageEvent;
import Y8.FastPassMessageEvent;
import Y8.FutureMultiMessageEvent;
import Y8.LoadingDialogEvent;
import Y8.NotificationSnackbarEvent;
import Y8.RadioNodeAdvertiseEvent;
import Y8.ShowBeforeLoginDialogEvent;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.OlcApplication;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.AlarmReceiver;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.u0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.C0684x;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p039n9.C1423e;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p070x8.C1717d;
import p070x8.C1722e;
import p070x8.NoticeSmartKeyData;
import p070x8.R2;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0006J)\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010\u0006J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006J\u0011\u0010&\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\b\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u0006J\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u0006J\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u0006R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001b\u0010S\u001a\u00020N8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR.\u0010}\u001a\b\u0012\u0004\u0012\u00020u0t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bv\u0010w\u0012\u0004\b|\u0010\u0006\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u008d\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R4\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010t8\u0006@\u0006X\u0087.¢\u0006\u001c\n\u0005\b\u008f\u0001\u0010w\u0012\u0005\b\u0092\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010y\"\u0005\b\u0091\u0001\u0010{R&\u0010\u0097\u0001\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010V\u001a\u0005\b\u0095\u0001\u0010X\"\u0005\b\u0096\u0001\u0010ZR*\u0010\u009f\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¯\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010³\u0001\u001a\u00030°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010´\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b\u0099\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010Â\u0001\u001a\u00030»\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Í\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010È\u00010Ç\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R'\u0010Ñ\u0001\u001a\n\u0012\u0005\u0012\u00030Î\u00010Ç\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÏ\u0001\u0010Ê\u0001\u001a\u0006\bÐ\u0001\u0010Ì\u0001R\u001f\u0010Ô\u0001\u001a\n\u0012\u0005\u0012\u00030Ò\u00010Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ê\u0001R\u001f\u0010Ù\u0001\u001a\n\u0012\u0005\u0012\u00030Ö\u00010Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R \u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020\t0Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R!\u0010à\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Þ\u00010Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ê\u0001R'\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030»\u00010Ç\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bá\u0001\u0010Ê\u0001\u001a\u0006\bâ\u0001\u0010Ì\u0001¨\u0006ä\u0001"}, d2 = {"LI8/q0;", "Landroidx/appcompat/app/c;", "Lk9/g;", "Lk9/A;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "<init>", "()V", "LY8/n;", "event", "Lza/G;", "n3", "(LY8/n;)V", "LY8/o;", "p3", "(LY8/o;)V", "LY8/s;", "s3", "(LY8/s;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onPause", "LA9/a;", "noticeData", "L0", "(LA9/a;)V", "D0", "Landroid/view/View;", "V2", "()Landroid/view/View;", "LY8/t;", "u3", "(LY8/t;)V", "z4", "y4", "A4", "LA9/l;", "c", "LA9/l;", "d3", "()LA9/l;", "v4", "(LA9/l;)V", "noticeSnackbarManager", "Ljp/tokyodisneyresort/portalapp/ui/a;", "d", "Ljp/tokyodisneyresort/portalapp/ui/a;", "e3", "()Ljp/tokyodisneyresort/portalapp/ui/a;", "w4", "(Ljp/tokyodisneyresort/portalapp/ui/a;)V", "radioNodeAdvertiseManager", "Lic/b;", "e", "Lic/b;", "baseCompositeSubscription", "LG8/f;", "f", "LG8/f;", "requestWorker", "Landroidx/lifecycle/K$b;", "g", "Landroidx/lifecycle/K$b;", "h3", "()Landroidx/lifecycle/K$b;", "setViewModelFactory", "(Landroidx/lifecycle/K$b;)V", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/BaseScreenStore;", "h", "Lza/k;", "U2", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BaseScreenStore;", "baseSharedStore", "Lx8/e;", "i", "Lx8/e;", "T2", "()Lx8/e;", "setBaseSharedActionCreator", "(Lx8/e;)V", "baseSharedActionCreator", "Lw8/d;", "j", "Lw8/d;", "O2", "()Lw8/d;", "setBaseDispatcher", "(Lw8/d;)V", "baseDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "c3", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "setNewsStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;)V", "newsStoreWrapper", "Lx8/R2;", "l", "Lx8/R2;", "a3", "()Lx8/R2;", "setNewsActionCreator", "(Lx8/R2;)V", "newsActionCreator", "Lw8/q;", "LD8/C;", "m", "Lw8/q;", "b3", "()Lw8/q;", "setNewsDispatcher", "(Lw8/q;)V", "getNewsDispatcher$annotations", "newsDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "n", "Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "R2", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "setBaseFastPassStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;)V", "baseFastPassStoreWrapper", "Lx8/d;", "o", "Lx8/d;", "P2", "()Lx8/d;", "setBaseFastPassActionCreator", "(Lx8/d;)V", "baseFastPassActionCreator", "LD8/a;", "p", "Q2", "setBaseFastPassDispathcer", "getBaseFastPassDispathcer$annotations", "baseFastPassDispathcer", "q", "S2", "setBaseScreenActionCreator", "baseScreenActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "r", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Y2", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "s", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "g3", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw7/U;", "t", "Lw7/U;", "X2", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/AlarmReceiver;", "u", "Ljp/tokyodisneyresort/portalapp/ui/AlarmReceiver;", "alarmReceiver", "LL8/I;", "v", "LL8/I;", "()LL8/I;", "E0", "(LL8/I;)V", "loadingDialogFragment", "", "w", "Z", "Z2", "()Z", "setNeedFetchWhenMobileOrderCancel", "(Z)V", "needFetchWhenMobileOrderCancel", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "x", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "preferencesListener", "Landroidx/lifecycle/u;", "LQ7/b;", "y", "Landroidx/lifecycle/u;", "W2", "()Landroidx/lifecycle/u;", "deepLinkStartServiceResultObserver", "Lw8/t;", "z", "f3", "requestStatusObserver", "LB8/b;", "A", "actionsErrorObserver", "Lc/c;", "", "B", "Lc/c;", "requestBluetoothPermissionLauncher", "Lkotlin/Function0;", "C", "LKa/a;", "onGrantedBluetoothPermission", "LQ7/a;", "D", "deepLinkInfoObserver", "E", "i3", "isPhotoSavedObserver", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class q0 extends androidx.appcompat.app.c implements p029k9.g, p029k9.A, InterfaceC1272b0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public A9.l noticeSnackbarManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public jp.tokyodisneyresort.portalapp.ui.a radioNodeAdvertiseManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ic.b baseCompositeSubscription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private G8.f requestWorker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public androidx.lifecycle.K.b viewModelFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public C1722e baseSharedActionCreator;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public p066w8.d baseDispatcher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public NewsStoreWrapper newsStoreWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public R2 newsActionCreator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<D8.C> newsDispatcher;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public BaseFastPassStoreWrapper baseFastPassStoreWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @o7.a
    public C1717d baseFastPassActionCreator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<BaseFastPassState> baseFastPassDispathcer;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @o7.a
    public C1722e baseScreenActionCreator;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private L8.I loadingDialogFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final p079za.k baseSharedStore = new androidx.lifecycle.J(p032kotlin.jvm.internal.O.b(BaseScreenStore.class), new b(this), new Ka.a() { // from class: I8.I
        @Override // Ka.a
        public final Object invoke() {
            return q0.K2(this.a);
        }
    }, new c(null, this));

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private AlarmReceiver alarmReceiver = new AlarmReceiver();

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean needFetchWhenMobileOrderCancel = true;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final SharedPreferences.OnSharedPreferenceChangeListener preferencesListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: I8.J
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            q0.s4(this.a, sharedPreferences, str);
        }
    };

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final androidx.lifecycle.u<Q7.b> deepLinkStartServiceResultObserver = new androidx.lifecycle.u() { // from class: I8.K
        public final void b(Object obj) {
            q0.N2(this.a, (Q7.b) obj);
        }
    };

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final androidx.lifecycle.u<RequestStatus> requestStatusObserver = new androidx.lifecycle.u() { // from class: I8.L
        public final void b(Object obj) {
            q0.u4(this.a, (RequestStatus) obj);
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final androidx.lifecycle.u<B8.b> actionsErrorObserver = new androidx.lifecycle.u() { // from class: I8.M
        public final void b(Object obj) {
            q0.H2(this.a, (B8.b) obj);
        }
    };

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final c.c<String> requestBluetoothPermissionLauncher = registerForActivityResult(new d.c(), new c.b() { // from class: I8.N
        public final void a(Object obj) {
            q0.t4(this.a, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Ka.a<p079za.G> onGrantedBluetoothPermission = new Ka.a() { // from class: I8.O
        @Override // Ka.a
        public final Object invoke() {
            return q0.r3();
        }
    };

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final androidx.lifecycle.u<Q7.a> deepLinkInfoObserver = new androidx.lifecycle.u() { // from class: I8.P
        public final void b(Object obj) {
            q0.L2(this.a, (Q7.a) obj);
        }
    };

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final androidx.lifecycle.u<Boolean> isPhotoSavedObserver = new androidx.lifecycle.u() { // from class: I8.Q
        public final void b(Object obj) {
            q0.j3(this.a, ((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: compiled from: BaseActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[NotificationSnackbarEvent.a.values().length];
            try {
                iArr[NotificationSnackbarEvent.a.NEXT_PLAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationSnackbarEvent.a.TPS_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[L8.h0.values().length];
            try {
                iArr2[L8.h0.MOBILE_ORDER_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[L8.h0.STANDBY_PASS_OR_PREMIER_ACCESS_ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[L8.h0.TVC2_NEW_RESERVATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "Landroidx/lifecycle/M;", "a", "()Landroidx/lifecycle/M;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b extends AbstractC1348v implements Ka.a<androidx.lifecycle.M> {
        final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.M invoke() {
            return this.a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "VM", "LH0/a;", "a", "()LH0/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class c extends AbstractC1348v implements Ka.a<H0.a> {
        final /* synthetic */ Ka.a a;
        final /* synthetic */ ComponentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ka.a aVar, ComponentActivity componentActivity) {
            super(0);
            this.a = aVar;
            this.b = componentActivity;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final H0.a invoke() {
            H0.a aVar;
            Ka.a aVar2 = this.a;
            return (aVar2 == null || (aVar = (H0.a) aVar2.invoke()) == null) ? this.b.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G A3(q0 q0Var, ShowSnackbarEvent f) {
        q0Var.d3().f(f.getNoticeData());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G C3(q0 q0Var, LoadingDialogEvent loadingDialogEvent) {
        p066w8.s progress = loadingDialogEvent.getProgress();
        p066w8.u displayType = loadingDialogEvent.getDisplayType();
        if (q0Var.getLoadingDialogFragment() == null && displayType == p066w8.u.FULL_SCREEN && progress == p066w8.s.REQUESTING) {
            q0Var.x4(q0Var);
        } else if (q0Var.getLoadingDialogFragment() != null && displayType == p066w8.u.FULL_SCREEN && progress == p066w8.s.SUCCEEDED) {
            q0Var.o();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G E3(final q0 q0Var, List list) {
        Object next;
        C1346t.c(list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((NewsRealmObject) next).in(v7.f.a.Z()));
        final NewsRealmObject newsRealmObject = (NewsRealmObject) next;
        if (newsRealmObject != null) {
            String string = q0Var.getString(R.string.label_snack_bar_title_important);
            C1346t.e(string, "getString(...)");
            q0Var.d3().f(new A9.a.InformationNotice(string, newsRealmObject.getTitle(), new Ka.a() { // from class: I8.W
                @Override // Ka.a
                public final Object invoke() {
                    return q0.F3(this.a, newsRealmObject);
                }
            }, new Ka.a() { // from class: I8.X
                @Override // Ka.a
                public final Object invoke() {
                    return q0.G3(this.a, newsRealmObject);
                }
            }));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G F3(q0 q0Var, NewsRealmObject newsRealmObject) {
        p066w8.q.g(q0Var.b3(), new Ka.a[]{q0Var.a3().f(newsRealmObject.getId())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G G3(q0 q0Var, NewsRealmObject newsRealmObject) {
        q0Var.startActivity(NewsDetailActivity.INSTANCE.a(q0Var, newsRealmObject.getId()));
        p066w8.q.g(q0Var.b3(), new Ka.a[]{q0Var.a3().h(newsRealmObject.getId())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H2(final q0 q0Var, final B8.b it) {
        C1346t.f(it, "it");
        q0Var.o();
        if (C1346t.a(it.getErrorTag(), "ERROR_TAG_DISPATCH_UPDATE_ORDER")) {
            jp.tokyodisneyresort.portalapp.utils.K.s(q0Var, it.getError(), new Ka.a() { // from class: I8.Z
                @Override // Ka.a
                public final Object invoke() {
                    return q0.J2();
                }
            }, new Ka.a() { // from class: I8.Y
                @Override // Ka.a
                public final Object invoke() {
                    return q0.I2(this.a, it);
                }
            }, jp.tokyodisneyresort.portalapp.utils.L.SNACKBAR, null, false, 96, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I2(q0 q0Var, B8.b bVar) {
        p066w8.d dVarO2 = q0Var.O2();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarO2, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G I3(q0 q0Var, Y8.A a2) {
        String receiptNo = a2.getReceiptNo();
        String hotelCodeValue = a2.getHotelCodeValue();
        if (receiptNo != null && hotelCodeValue != null) {
            p066w8.d dVarO2 = q0Var.O2();
            C1722e c1722eT2 = q0Var.T2();
            Context baseContext = q0Var.getBaseContext();
            C1346t.e(baseContext, "getBaseContext(...)");
            p066w8.d.c(dVarO2, new ActionCreate[]{c1722eT2.u(baseContext, receiptNo, hotelCodeValue)}, null, null, 6, null);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J2() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.K.b K2(q0 q0Var) {
        return q0Var.h3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K3(q0 q0Var, Y8.z zVar) {
        q0Var.d3().f(new A9.a.OnlineCheckInAssignNotice(zVar.getTitle(), zVar.getMessage(), null, 4, null));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void L2(final q0 q0Var, Q7.a aVar) {
        if (aVar == null) {
            return;
        }
        p066w8.d.c(q0Var.O2(), new ActionCreate[]{q0Var.T2().j()}, null, null, 6, null);
        if (aVar instanceof Q7.a.f) {
            Restaurant restaurantA = ((Q7.a.f) aVar).a();
            if (restaurantA != null) {
                q0Var.startActivityForResult(DetailActivity.Companion.b(DetailActivity.INSTANCE, q0Var, restaurantA.getId(), T7.h.e, false, restaurantA.K6(), false, false, ta.n.c.b, 104, null), 1043);
                return;
            }
            return;
        }
        if (aVar instanceof Q7.a.a) {
            AttractionV2 attractionV2A = ((Q7.a.a) aVar).a();
            if (attractionV2A != null) {
                q0Var.startActivityForResult(DetailActivity.Companion.b(DetailActivity.INSTANCE, q0Var, attractionV2A.getId(), T7.h.b, false, attractionV2A.K6(), false, false, ta.n.c.b, 104, null), 1043);
                return;
            }
            return;
        }
        if (aVar instanceof Q7.a.b) {
            P7.a aVarA = ((Q7.a.b) aVar).a();
            if (aVarA != null) {
                q0Var.startActivityForResult(DetailActivity.Companion.b(DetailActivity.INSTANCE, q0Var, aVarA.getId(), C1952v.e(aVarA), false, aVarA.K6(), false, false, ta.n.c.b, 104, null), 1043);
                return;
            }
            return;
        }
        if (aVar instanceof Q7.a.d) {
            Z7.g loginSession = ((User) q0Var.g3().getUserStore().b()).getLoginSession();
            if (loginSession != null ? loginSession.f() : false) {
                InterfaceC1272b0.a.d(q0Var, q0Var, y0.I, ((Q7.a.d) aVar).a(), null, ta.n.c.b, 8, null);
                return;
            } else {
                p066w8.d.c(q0Var.O2(), new ActionCreate[]{q0Var.S2().x(aVar)}, null, null, 6, null);
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1041));
                return;
            }
        }
        if (aVar instanceof Q7.a.l) {
            Q7.a.l lVar = (Q7.a.l) aVar;
            Uri data = lVar.a().getData();
            if (data != null) {
                String strJ = l1.j(data, q0Var);
                if (Ua.s.i0(strJ)) {
                    return;
                }
                U7.a.j(q0Var, strJ, lVar.a());
                return;
            }
            return;
        }
        if (aVar instanceof Q7.a.c) {
            Z7.g loginSession2 = ((User) q0Var.g3().getUserStore().b()).getLoginSession();
            if (loginSession2 != null ? loginSession2.f() : false) {
                return;
            }
            X8.a.a.b(new ShowBeforeLoginDialogEvent(1044));
            return;
        }
        if (aVar instanceof Q7.a.e) {
            X8.a.a.b(new ShowDialogEvent(L8.Y.INSTANCE.b(new Ka.l() { // from class: I8.b0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return q0.M2(this.a, (L8.Y.a) obj);
                }
            }), "OlcBlurDialogFragment"));
            return;
        }
        if (aVar instanceof Q7.a.h) {
            Z7.g loginSession3 = ((User) q0Var.g3().getUserStore().b()).getLoginSession();
            if (loginSession3 != null ? loginSession3.f() : false) {
                p066w8.d.c(q0Var.O2(), new ActionCreate[]{q0Var.T2().n()}, null, null, 6, null);
                return;
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1017));
                return;
            }
        }
        if (aVar instanceof Q7.a.i) {
            q0Var.startActivity(PhotoMapActivity.INSTANCE.a(q0Var));
            return;
        }
        if (aVar instanceof Q7.a.j) {
            Z7.g loginSession4 = ((User) q0Var.g3().getUserStore().b()).getLoginSession();
            if (loginSession4 != null ? loginSession4.f() : false) {
                q0Var.z4();
                return;
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1047));
                return;
            }
        }
        if (aVar instanceof Q7.a.k) {
            Z7.g loginSession5 = ((User) q0Var.g3().getUserStore().b()).getLoginSession();
            if (loginSession5 != null ? loginSession5.f() : false) {
                q0Var.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, q0Var, y0.b, null, null, 12, null), 1049);
                return;
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1048));
                return;
            }
        }
        if (!(aVar instanceof Q7.a.g)) {
            throw new NoWhenBranchMatchedException();
        }
        C1277e c1277e = C1277e.a;
        UserInfoRealmObject userInfo = ((User) q0Var.g3().getUserStore().b()).getUserInfo();
        jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink brazeDeepLinkE = c1277e.e(userInfo != null ? userInfo.en() : null, ((Q7.a.g) aVar).a());
        q0Var.startActivity(BrazeRoutingActivity.INSTANCE.a(q0Var, brazeDeepLinkE));
        q0Var.X2().P(brazeDeepLinkE.getMaTarget(), brazeDeepLinkE.getMaLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G M2(q0 q0Var, L8.Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(q0Var.getString(R.string.label_ticket_receive_function_close_dialog_message));
        build.c(true);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M3(q0 q0Var, ExperienceShareMessageEvent experienceShareMessageEvent) {
        q0Var.d3().f(new A9.a.ExperienceShareMessageNotice(experienceShareMessageEvent.getTitle(), experienceShareMessageEvent.getMessage(), new Ka.a() { // from class: I8.d0
            @Override // Ka.a
            public final Object invoke() {
                return q0.N3();
            }
        }));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void N2(q0 q0Var, Q7.b bVar) {
        if (bVar == null) {
            return;
        }
        q0Var.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N3() {
        X8.a.a.b(new Y8.u());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P3(q0 q0Var, FutureMultiMessageEvent futureMultiMessageEvent) {
        q0Var.d3().f(new A9.a.FutureMultiMessageNotice(futureMultiMessageEvent.getTitle(), futureMultiMessageEvent.getMessage(), new Ka.a() { // from class: I8.g0
            @Override // Ka.a
            public final Object invoke() {
                return q0.Q3();
            }
        }));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q3() {
        X8.a.a.b(new Y8.v());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S3(q0 q0Var, Y8.s sVar) {
        C1346t.c(sVar);
        q0Var.s3(sVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U3(q0 q0Var, Y8.t tVar) {
        C1346t.c(tVar);
        q0Var.u3(tVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W3(q0 q0Var, Y8.o oVar) {
        C1346t.c(oVar);
        q0Var.p3(oVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y3(final q0 q0Var, NotificationSnackbarEvent notificationSnackbarEvent) {
        A9.a nextPlanNotice;
        String title = notificationSnackbarEvent.getTitle();
        String message = notificationSnackbarEvent.getMessage();
        int i = a.a[notificationSnackbarEvent.getType().ordinal()];
        if (i == 1) {
            nextPlanNotice = new A9.a.NextPlanNotice(title, message, new Ka.a() { // from class: I8.h0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.Z3();
                }
            });
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            nextPlanNotice = new A9.a.TpsEndNotice(title, message, new Ka.a() { // from class: I8.i0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.a4();
                }
            }, new Ka.a() { // from class: I8.j0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.b4(this.a);
                }
            });
        }
        q0Var.d3().f(nextPlanNotice);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z3() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a4() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G b4(q0 q0Var) {
        Intent intentD = TpsWebViewActivity.INSTANCE.d(q0Var);
        intentD.setFlags(536870912);
        q0Var.startActivity(intentD);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d4(q0 q0Var, Y8.n nVar) {
        C1346t.c(nVar);
        q0Var.n3(nVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f4(q0 q0Var, FastPassMessageEvent fastPassMessageEvent) {
        q0Var.d3().f(new A9.a.FastPassMessageNotice(null, fastPassMessageEvent.getMessage(), null, 5, null));
        X8.a.a.b(new Y8.w());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G h4(q0 q0Var, Y8.l lVar) {
        C1936n.k(q0Var);
        C1936n.A(q0Var, C1321q.c1(lVar.getFastPassEntitlementResponse().an()));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void j3(q0 q0Var, boolean z) {
        if (z) {
            p066w8.d.c(q0Var.O2(), new ActionCreate[]{q0Var.T2().l()}, null, null, 6, null);
            q0Var.startActivity(PhotoKeyActivity.Companion.b(PhotoKeyActivity.INSTANCE, q0Var, null, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G j4(q0 q0Var, AbstractC0579e abstractC0579e) {
        p066w8.d dVarO2 = q0Var.O2();
        C1722e c1722eS2 = q0Var.S2();
        C1346t.c(abstractC0579e);
        p066w8.d.c(dVarO2, new ActionCreate[]{c1722eS2.s(abstractC0579e)}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G k3(q0 q0Var, SmartKeyRealmObject smartKeyRealmObject) {
        if (smartKeyRealmObject != null) {
            u0.m(q0Var, smartKeyRealmObject);
            X8.a.a.b(new Y8.H());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G l3(q0 q0Var, NoticeSmartKeyData it) {
        C1346t.f(it, "it");
        u0.i(q0Var, it.a(), it.b());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G l4(final q0 q0Var, final RadioNodeAdvertiseEvent radioNodeAdvertiseEvent) {
        Ka.a<p079za.G> aVar = new Ka.a() { // from class: I8.l0
            @Override // Ka.a
            public final Object invoke() {
                return q0.m4(this.a, radioNodeAdvertiseEvent);
            }
        };
        q0Var.onGrantedBluetoothPermission = aVar;
        if (Build.VERSION.SDK_INT < 31) {
            aVar.invoke();
        } else if (C1936n.l(q0Var, "android.permission.BLUETOOTH_ADVERTISE")) {
            q0Var.onGrantedBluetoothPermission.invoke();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G m3(boolean z) {
        v7.f.a.P0(b8.h.a);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G m4(q0 q0Var, RadioNodeAdvertiseEvent radioNodeAdvertiseEvent) {
        BluetoothAdapter adapter;
        Object systemService = q0Var.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (!radioNodeAdvertiseEvent.getIsEnable() || radioNodeAdvertiseEvent.a().isEmpty() || bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null || !adapter.isEnabled()) {
            if (jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.d()) {
                q0Var.e3().k();
            }
        } else if (!jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.d()) {
            q0Var.e3().i(radioNodeAdvertiseEvent.a());
        }
        return p079za.G.a;
    }

    private final void n3(final Y8.n event) {
        if (event instanceof Y8.n.ShowSnackBar) {
            Y8.n.ShowSnackBar showSnackBar = (Y8.n.ShowSnackBar) event;
            d3().f(new A9.a.FastPassNotice(showSnackBar.getTitle(), showSnackBar.getMessage(), new Ka.a() { // from class: I8.f0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.o3(event, this);
                }
            }));
        } else {
            if (!(event instanceof Y8.n.ShowFastPass)) {
                throw new NoWhenBranchMatchedException();
            }
            p066w8.q.g(Q2(), new Ka.a[]{P2().e(((Y8.n.ShowFastPass) event).a())}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o3(Y8.n nVar, q0 q0Var) {
        Y8.n.ShowSnackBar showSnackBar = (Y8.n.ShowSnackBar) nVar;
        if (showSnackBar.a().isEmpty()) {
            C0684x.a.b(showSnackBar.getErrorMessage());
        } else {
            p066w8.q.g(q0Var.Q2(), new Ka.a[]{q0Var.P2().e(showSnackBar.a())}, null, null, 6, null);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o4(U7.c cVar) {
        return Boolean.valueOf(cVar != null);
    }

    private final void p3(final Y8.o event) {
        if (event instanceof Y8.o.ShowSnackBar) {
            Y8.o.ShowSnackBar showSnackBar = (Y8.o.ShowSnackBar) event;
            d3().f(new A9.a.FutureMultiPromotionNotice(showSnackBar.getTitle(), showSnackBar.getMessage(), new Ka.a() { // from class: I8.k0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.q3(this.a, event);
                }
            }));
        } else {
            if (!(event instanceof Y8.o.ShowFastPass)) {
                throw new NoWhenBranchMatchedException();
            }
            p066w8.q.g(Q2(), new Ka.a[]{P2().e(C1321q.c1(((Y8.o.ShowFastPass) event).a()))}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p4(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G q3(q0 q0Var, Y8.o oVar) {
        p066w8.q.g(q0Var.Q2(), new Ka.a[]{q0Var.P2().e(((Y8.o.ShowSnackBar) oVar).a())}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G q4(q0 q0Var, U7.c cVar) {
        Date date = new Date();
        C1346t.c(cVar);
        if (C1959z.x(cVar)) {
            if (C1959z.u(cVar, date, null, 2, null)) {
                q0Var.startActivity(FastPassInfoActivity.INSTANCE.a(q0Var, cVar));
            } else {
                C0684x.a.a(q0Var, cVar);
            }
        } else if (C1959z.j(cVar)) {
            q0Var.startActivity(FastPassInfoActivity.INSTANCE.a(q0Var, cVar));
        } else {
            C0684x.a.a(q0Var, cVar);
        }
        p066w8.q.g(q0Var.Q2(), new Ka.a[]{q0Var.P2().c()}, null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r3() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void s3(final Y8.s event) {
        if (event instanceof Y8.s.ShowSnackBar) {
            Y8.s.ShowSnackBar showSnackBar = (Y8.s.ShowSnackBar) event;
            d3().f(new A9.a.MobileOrderNotice(showSnackBar.getTitle(), showSnackBar.getMessage(), new Ka.a() { // from class: I8.a0
                @Override // Ka.a
                public final Object invoke() {
                    return q0.t3(this.a, event);
                }
            }));
        } else {
            if (!(event instanceof Y8.s.ShowMobileOrder)) {
                throw new NoWhenBranchMatchedException();
            }
            p066w8.d.c(O2(), new ActionCreate[]{S2().v(((Y8.s.ShowMobileOrder) event).getOrderId())}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void s4(q0 q0Var, SharedPreferences sharedPreferences, String str) {
        if (str != null && str.hashCode() == 1695863170 && str.equals("ticket_visited_type")) {
            C1936n.j(q0Var);
            if (v7.f.a.Z() != p058ta.m.NONE) {
                C1936n.D(q0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t3(q0 q0Var, Y8.s sVar) {
        p066w8.d.c(q0Var.O2(), new ActionCreate[]{q0Var.S2().v(((Y8.s.ShowSnackBar) sVar).getOrderId())}, p066w8.u.FULL_SCREEN, null, 4, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t4(q0 q0Var, boolean z) {
        if (z) {
            q0Var.onGrantedBluetoothPermission.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u4(q0 q0Var, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        p066w8.s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == p066w8.s.REQUESTING) {
            q0Var.x4(q0Var);
        } else if (displayType == uVar && progress == p066w8.s.SUCCEEDED) {
            q0Var.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G v3(q0 q0Var, ShowDialogEvent showDialogEvent) {
        androidx.fragment.app.o dialog = showDialogEvent.getDialog();
        String tag = showDialogEvent.getTag();
        if (q0Var.getSupportFragmentManager().n0(tag) == null) {
            dialog.N(q0Var.getSupportFragmentManager(), tag);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x3(final q0 q0Var, final ShowBeforeLoginDialogEvent showBeforeLoginDialogEvent) {
        new C1423e(new Ka.a() { // from class: I8.c0
            @Override // Ka.a
            public final Object invoke() {
                return q0.y3(showBeforeLoginDialogEvent, q0Var);
            }
        }).N(q0Var.getSupportFragmentManager(), "BeforeLoginDialogFragment");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G y3(ShowBeforeLoginDialogEvent showBeforeLoginDialogEvent, q0 q0Var) {
        Integer requestCode = showBeforeLoginDialogEvent.getRequestCode();
        if (requestCode != null) {
            q0Var.startActivityForResult(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a(q0Var), requestCode.intValue());
        } else {
            q0Var.startActivity(jp.tokyodisneyresort.portalapp.ui.login.a.INSTANCE.a(q0Var));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final void A4() {
        G8.f fVar = this.requestWorker;
        if (fVar == null) {
            C1346t.w("requestWorker");
            fVar = null;
        }
        fVar.l();
    }

    @Override // p029k9.A
    public void D0() {
        d3().b();
    }

    @Override // p029k9.g
    public void E0(L8.I i) {
        this.loadingDialogFragment = i;
    }

    @Override // p029k9.A
    public void L0(A9.a noticeData) {
        C1346t.f(noticeData, "noticeData");
        d3().f(noticeData);
    }

    public final p066w8.d O2() {
        p066w8.d dVar = this.baseDispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("baseDispatcher");
        return null;
    }

    public final C1717d P2() {
        C1717d c1717d = this.baseFastPassActionCreator;
        if (c1717d != null) {
            return c1717d;
        }
        C1346t.w("baseFastPassActionCreator");
        return null;
    }

    public final p066w8.q<BaseFastPassState> Q2() {
        p066w8.q<BaseFastPassState> qVar = this.baseFastPassDispathcer;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("baseFastPassDispathcer");
        return null;
    }

    public final BaseFastPassStoreWrapper R2() {
        BaseFastPassStoreWrapper baseFastPassStoreWrapper = this.baseFastPassStoreWrapper;
        if (baseFastPassStoreWrapper != null) {
            return baseFastPassStoreWrapper;
        }
        C1346t.w("baseFastPassStoreWrapper");
        return null;
    }

    public final C1722e S2() {
        C1722e c1722e = this.baseScreenActionCreator;
        if (c1722e != null) {
            return c1722e;
        }
        C1346t.w("baseScreenActionCreator");
        return null;
    }

    public final C1722e T2() {
        C1722e c1722e = this.baseSharedActionCreator;
        if (c1722e != null) {
            return c1722e;
        }
        C1346t.w("baseSharedActionCreator");
        return null;
    }

    public final BaseScreenStore U2() {
        return (BaseScreenStore) this.baseSharedStore.getValue();
    }

    public abstract View V2();

    public androidx.lifecycle.u<Q7.b> W2() {
        return this.deepLinkStartServiceResultObserver;
    }

    public final w7.U X2() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper Y2() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public boolean getNeedFetchWhenMobileOrderCancel() {
        return this.needFetchWhenMobileOrderCancel;
    }

    public final R2 a3() {
        R2 r2 = this.newsActionCreator;
        if (r2 != null) {
            return r2;
        }
        C1346t.w("newsActionCreator");
        return null;
    }

    public final p066w8.q<D8.C> b3() {
        p066w8.q<D8.C> qVar = this.newsDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("newsDispatcher");
        return null;
    }

    public final NewsStoreWrapper c3() {
        NewsStoreWrapper newsStoreWrapper = this.newsStoreWrapper;
        if (newsStoreWrapper != null) {
            return newsStoreWrapper;
        }
        C1346t.w("newsStoreWrapper");
        return null;
    }

    public final A9.l d3() {
        A9.l lVar = this.noticeSnackbarManager;
        if (lVar != null) {
            return lVar;
        }
        C1346t.w("noticeSnackbarManager");
        return null;
    }

    public final jp.tokyodisneyresort.portalapp.ui.a e3() {
        jp.tokyodisneyresort.portalapp.ui.a aVar = this.radioNodeAdvertiseManager;
        if (aVar != null) {
            return aVar;
        }
        C1346t.w("radioNodeAdvertiseManager");
        return null;
    }

    public androidx.lifecycle.u<RequestStatus> f3() {
        return this.requestStatusObserver;
    }

    public final UserStoreWrapper g3() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    public final androidx.lifecycle.K.b h3() {
        androidx.lifecycle.K.b bVar = this.viewModelFactory;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("viewModelFactory");
        return null;
    }

    public androidx.lifecycle.u<Boolean> i3() {
        return this.isPhotoSavedObserver;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void l0(Fragment fragment, y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.c(this, fragment, y0Var, str, str2, nVar);
    }

    @Override // p029k9.g
    public void o() {
        k9.g.a.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.u*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1040 && L8.h0.INSTANCE.a(data) == L8.h0.MOBILE_ORDER_CANCELED && getNeedFetchWhenMobileOrderCancel()) {
            setResult(requestCode, data);
            O2().b(new ActionCreate[]{T2().m()}, p066w8.u.FULL_SCREEN, "ERROR_TAG_DISPATCH_UPDATE_ORDER");
            return;
        }
        Q7.b.d bVar = null;
        if (requestCode == 1043 && resultCode == -1) {
            L8.h0 h0VarA = L8.h0.INSTANCE.a(data);
            int i = h0VarA != null ? a.b[h0VarA.ordinal()] : -1;
            if (i == 1) {
                bVar = new Q7.b.b(data);
            } else if (i == 2) {
                bVar = new Q7.b.c(data);
            } else if (i == 3) {
                bVar = new Q7.b.d(data);
            }
            if (bVar != null) {
                p066w8.d.c(O2(), new ActionCreate[]{S2().t(bVar)}, null, null, 6, null);
                return;
            }
            return;
        }
        if (requestCode == 1041 && resultCode == -1) {
            boolean booleanExtra = data != null ? data.getBooleanExtra("key_result_is_logged_in", false) : false;
            Object objE = U2().R().e();
            bVar = objE instanceof Q7.a.d ? (Q7.a.d) objE : null;
            if (!booleanExtra || bVar == null) {
                return;
            }
            InterfaceC1272b0.a.d(this, this, y0.I, bVar.a(), null, ta.n.c.b, 8, null);
            return;
        }
        if (requestCode == 1044 && resultCode == -1) {
            p066w8.d.c(O2(), new ActionCreate[]{T2().t(Q7.b.a.a)}, null, null, 6, null);
            return;
        }
        if (requestCode == 1017 && resultCode == -1) {
            p066w8.d.c(O2(), new ActionCreate[]{T2().n()}, null, null, 6, null);
            return;
        }
        if (requestCode == 1047 && resultCode == -1) {
            if (data != null ? data.getBooleanExtra("key_result_is_logged_in", false) : false) {
                z4();
            }
        } else if (requestCode == 1048 && resultCode == -1) {
            if (data != null ? data.getBooleanExtra("key_result_is_logged_in", false) : false) {
                startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, this, y0.b, null, null, 12, null), 1049);
            }
        } else if (requestCode == 1049 && resultCode == -1) {
            p066w8.d.c(O2(), new ActionCreate[]{S2().t(new Q7.b.e(data))}, null, null, 6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.u*/.onCreate(savedInstanceState);
        androidx.activity.r.b(this, (androidx.activity.F) null, (androidx.activity.F) null, 3, (Object) null);
        n0.g0 g0Var = new n0.g0(getWindow(), getWindow().getDecorView());
        g0Var.b(true);
        g0Var.a(true);
        y7.a.a.a(this).f(this);
        OlcApplication applicationContext = getApplicationContext();
        C1346t.d(applicationContext, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.OlcApplication");
        v4(applicationContext.m());
        this.requestWorker = new G8.f(this);
        w4(new jp.tokyodisneyresort.portalapp.ui.a(this));
        C1960z0.B(U2().T(), this, new Ka.l() { // from class: I8.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.k3(this.a, (SmartKeyRealmObject) obj);
            }
        });
        C1960z0.z(U2().S(), this, new Ka.l() { // from class: I8.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.l3(this.a, (NoticeSmartKeyData) obj);
            }
        });
        C1960z0.z(U2().U(), this, new Ka.l() { // from class: I8.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.m3(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*androidx.fragment.app.u*/.onPause();
        unregisterReceiver(this.alarmReceiver);
        d3().d();
        ic.b bVar = this.baseCompositeSubscription;
        if (bVar == null) {
            C1346t.w("baseCompositeSubscription");
            bVar = null;
        }
        bVar.d();
        v7.f.a.S().unregisterOnSharedPreferenceChangeListener(this.preferencesListener);
        U2().P().o(this);
        U2().Q().o(this);
        U2().f().o(this);
        U2().a().o(this);
        U2().W().o(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*androidx.fragment.app.u*/.onResume();
        d3().e();
        ic.b bVar = new ic.b();
        this.baseCompositeSubscription = bVar;
        X8.a aVar = X8.a.a;
        Tb.c cVarF = aVar.a(ShowDialogEvent.class).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: I8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.v3(this.a, (ShowDialogEvent) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: I8.c
            @Override // Xb.b
            public final void a(Object obj) {
                q0.w3(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.baseCompositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar2 = null;
        }
        Tb.c cVarF2 = aVar.a(ShowBeforeLoginDialogEvent.class).f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: I8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.x3(this.a, (ShowBeforeLoginDialogEvent) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: I8.A
            @Override // Xb.b
            public final void a(Object obj) {
                q0.z3(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.baseCompositeSubscription;
        if (bVar4 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar4 = null;
        }
        Tb.c cVarF3 = aVar.a(ShowSnackbarEvent.class).f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: I8.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.A3(this.a, (ShowSnackbarEvent) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: I8.C
            @Override // Xb.b
            public final void a(Object obj) {
                q0.B3(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.baseCompositeSubscription;
        if (bVar5 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar5 = null;
        }
        Tb.c cVarF4 = aVar.a(LoadingDialogEvent.class).f(new C0());
        final Ka.l lVar4 = new Ka.l() { // from class: I8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.C3(this.a, (LoadingDialogEvent) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: I8.E
            @Override // Xb.b
            public final void a(Object obj) {
                q0.D3(lVar4, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.baseCompositeSubscription;
        if (bVar6 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar6 = null;
        }
        Tb.c<R> cVarF5 = c3().getStore().d.f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: I8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.E3(this.a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: I8.G
            @Override // Xb.b
            public final void a(Object obj) {
                q0.H3(lVar5, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.baseCompositeSubscription;
        if (bVar7 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar7 = null;
        }
        Tb.c cVarF6 = aVar.a(Y8.A.class).f(new C0());
        final Ka.l lVar6 = new Ka.l() { // from class: I8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.I3(this.a, (Y8.A) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: I8.w
            @Override // Xb.b
            public final void a(Object obj) {
                q0.J3(lVar6, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar7, hVarV6);
        ic.b bVar8 = this.baseCompositeSubscription;
        if (bVar8 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar8 = null;
        }
        Tb.c cVarF7 = aVar.a(Y8.z.class).f(new C0());
        final Ka.l lVar7 = new Ka.l() { // from class: I8.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.K3(this.a, (Y8.z) obj);
            }
        };
        Tb.h hVarV7 = cVarF7.v(new Xb.b() { // from class: I8.T
            @Override // Xb.b
            public final void a(Object obj) {
                q0.L3(lVar7, obj);
            }
        });
        C1346t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVar8, hVarV7);
        ic.b bVar9 = this.baseCompositeSubscription;
        if (bVar9 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar9 = null;
        }
        Tb.c cVarF8 = aVar.a(ExperienceShareMessageEvent.class).f(new C0());
        final Ka.l lVar8 = new Ka.l() { // from class: I8.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.M3(this.a, (ExperienceShareMessageEvent) obj);
            }
        };
        Tb.h hVarV8 = cVarF8.v(new Xb.b() { // from class: I8.m0
            @Override // Xb.b
            public final void a(Object obj) {
                q0.O3(lVar8, obj);
            }
        });
        C1346t.e(hVarV8, "subscribe(...)");
        dc.b.a(bVar9, hVarV8);
        ic.b bVar10 = this.baseCompositeSubscription;
        if (bVar10 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar10 = null;
        }
        Tb.c cVarF9 = aVar.a(FutureMultiMessageEvent.class).f(new C0());
        final Ka.l lVar9 = new Ka.l() { // from class: I8.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.P3(this.a, (FutureMultiMessageEvent) obj);
            }
        };
        Tb.h hVarV9 = cVarF9.v(new Xb.b() { // from class: I8.o0
            @Override // Xb.b
            public final void a(Object obj) {
                q0.R3(lVar9, obj);
            }
        });
        C1346t.e(hVarV9, "subscribe(...)");
        dc.b.a(bVar10, hVarV9);
        ic.b bVar11 = this.baseCompositeSubscription;
        if (bVar11 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar11 = null;
        }
        Tb.c cVarF10 = aVar.a(Y8.s.class).f(new C0());
        final Ka.l lVar10 = new Ka.l() { // from class: I8.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.S3(this.a, (Y8.s) obj);
            }
        };
        Tb.h hVarV10 = cVarF10.v(new Xb.b() { // from class: I8.b
            @Override // Xb.b
            public final void a(Object obj) {
                q0.T3(lVar10, obj);
            }
        });
        C1346t.e(hVarV10, "subscribe(...)");
        dc.b.a(bVar11, hVarV10);
        ic.b bVar12 = this.baseCompositeSubscription;
        if (bVar12 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar12 = null;
        }
        Tb.c cVarF11 = aVar.a(Y8.t.class).f(new C0());
        final Ka.l lVar11 = new Ka.l() { // from class: I8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.U3(this.a, (Y8.t) obj);
            }
        };
        Tb.h hVarV11 = cVarF11.v(new Xb.b() { // from class: I8.e
            @Override // Xb.b
            public final void a(Object obj) {
                q0.V3(lVar11, obj);
            }
        });
        C1346t.e(hVarV11, "subscribe(...)");
        dc.b.a(bVar12, hVarV11);
        ic.b bVar13 = this.baseCompositeSubscription;
        if (bVar13 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar13 = null;
        }
        Tb.c cVarF12 = aVar.a(Y8.o.class).f(new C0());
        final Ka.l lVar12 = new Ka.l() { // from class: I8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.W3(this.a, (Y8.o) obj);
            }
        };
        Tb.h hVarV12 = cVarF12.v(new Xb.b() { // from class: I8.g
            @Override // Xb.b
            public final void a(Object obj) {
                q0.X3(lVar12, obj);
            }
        });
        C1346t.e(hVarV12, "subscribe(...)");
        dc.b.a(bVar13, hVarV12);
        ic.b bVar14 = this.baseCompositeSubscription;
        if (bVar14 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar14 = null;
        }
        Tb.c cVarF13 = aVar.a(NotificationSnackbarEvent.class).f(new C0());
        final Ka.l lVar13 = new Ka.l() { // from class: I8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.Y3(this.a, (NotificationSnackbarEvent) obj);
            }
        };
        Tb.h hVarV13 = cVarF13.v(new Xb.b() { // from class: I8.i
            @Override // Xb.b
            public final void a(Object obj) {
                q0.c4(lVar13, obj);
            }
        });
        C1346t.e(hVarV13, "subscribe(...)");
        dc.b.a(bVar14, hVarV13);
        ic.b bVar15 = this.baseCompositeSubscription;
        if (bVar15 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar15 = null;
        }
        Tb.c cVarF14 = aVar.a(Y8.n.class).f(new C0());
        final Ka.l lVar14 = new Ka.l() { // from class: I8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.d4(this.a, (Y8.n) obj);
            }
        };
        Tb.h hVarV14 = cVarF14.v(new Xb.b() { // from class: I8.k
            @Override // Xb.b
            public final void a(Object obj) {
                q0.e4(lVar14, obj);
            }
        });
        C1346t.e(hVarV14, "subscribe(...)");
        dc.b.a(bVar15, hVarV14);
        ic.b bVar16 = this.baseCompositeSubscription;
        if (bVar16 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar16 = null;
        }
        Tb.c cVarF15 = aVar.a(FastPassMessageEvent.class).f(new C0());
        final Ka.l lVar15 = new Ka.l() { // from class: I8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.f4(this.a, (FastPassMessageEvent) obj);
            }
        };
        Tb.h hVarV15 = cVarF15.v(new Xb.b() { // from class: I8.n
            @Override // Xb.b
            public final void a(Object obj) {
                q0.g4(lVar15, obj);
            }
        });
        C1346t.e(hVarV15, "subscribe(...)");
        dc.b.a(bVar16, hVarV15);
        ic.b bVar17 = this.baseCompositeSubscription;
        if (bVar17 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar17 = null;
        }
        Tb.c cVarF16 = aVar.a(Y8.l.class).f(new C0());
        final Ka.l lVar16 = new Ka.l() { // from class: I8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.h4(this.a, (Y8.l) obj);
            }
        };
        Tb.h hVarV16 = cVarF16.v(new Xb.b() { // from class: I8.q
            @Override // Xb.b
            public final void a(Object obj) {
                q0.i4(lVar16, obj);
            }
        });
        C1346t.e(hVarV16, "subscribe(...)");
        dc.b.a(bVar17, hVarV16);
        ic.b bVar18 = this.baseCompositeSubscription;
        if (bVar18 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar18 = null;
        }
        Tb.c cVarF17 = aVar.a(AbstractC0579e.class).f(new C0());
        final Ka.l lVar17 = new Ka.l() { // from class: I8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.j4(this.a, (AbstractC0579e) obj);
            }
        };
        Tb.h hVarV17 = cVarF17.v(new Xb.b() { // from class: I8.s
            @Override // Xb.b
            public final void a(Object obj) {
                q0.k4(lVar17, obj);
            }
        });
        C1346t.e(hVarV17, "subscribe(...)");
        dc.b.a(bVar18, hVarV17);
        ic.b bVar19 = this.baseCompositeSubscription;
        if (bVar19 == null) {
            C1346t.w("baseCompositeSubscription");
            bVar19 = null;
        }
        Tb.c cVarF18 = aVar.a(RadioNodeAdvertiseEvent.class).f(new C0());
        final Ka.l lVar18 = new Ka.l() { // from class: I8.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.l4(this.a, (RadioNodeAdvertiseEvent) obj);
            }
        };
        Tb.h hVarV18 = cVarF18.v(new Xb.b() { // from class: I8.u
            @Override // Xb.b
            public final void a(Object obj) {
                q0.n4(lVar18, obj);
            }
        });
        C1346t.e(hVarV18, "subscribe(...)");
        dc.b.a(bVar19, hVarV18);
        ic.b bVar20 = this.baseCompositeSubscription;
        if (bVar20 == null) {
            C1346t.w("baseCompositeSubscription");
        } else {
            bVar3 = bVar20;
        }
        hc.a<U7.c> aVar2 = R2().getStore().c;
        final Ka.l lVar19 = new Ka.l() { // from class: I8.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.o4((U7.c) obj);
            }
        };
        Tb.c<R> cVarF19 = aVar2.k(new Xb.d() { // from class: I8.x
            @Override // Xb.d
            public final Object a(Object obj) {
                return q0.p4(lVar19, obj);
            }
        }).f(new C0());
        final Ka.l lVar20 = new Ka.l() { // from class: I8.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q0.q4(this.a, (U7.c) obj);
            }
        };
        Tb.h hVarV19 = cVarF19.v(new Xb.b() { // from class: I8.z
            @Override // Xb.b
            public final void a(Object obj) {
                q0.r4(lVar20, obj);
            }
        });
        C1346t.e(hVarV19, "subscribe(...)");
        dc.b.a(bVar3, hVarV19);
        AlarmReceiver alarmReceiver = this.alarmReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("jp.tokyodisneyresort.portalapp.ACTION_TPS_END_NOTIFICATION");
        intentFilter.addAction("jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION");
        intentFilter.addAction("jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION");
        intentFilter.addAction("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION");
        p079za.G g = p079za.G.a;
        C1936n.x(this, alarmReceiver, intentFilter);
        v7.f fVar = v7.f.a;
        fVar.S().registerOnSharedPreferenceChangeListener(this.preferencesListener);
        U2().P().i(this, this.deepLinkInfoObserver);
        U2().Q().i(this, W2());
        U2().f().i(this, f3());
        U2().a().i(this, this.actionsErrorObserver);
        U2().W().i(this, i3());
        if (fVar.e0()) {
            C1936n.E(this);
        }
    }

    protected void onStart() {
        super.onStart();
        d3().g(V2());
    }

    @Override // p029k9.g
    /* JADX INFO: renamed from: r, reason: from getter */
    public L8.I getLoadingDialogFragment() {
        return this.loadingDialogFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u3(Y8.t event) {
        C1346t.f(event, "event");
        InterfaceC1272b0.a.d(this, this, y0.I, event.getOrderId(), null, ta.n.c.b, 8, null);
        X2().J0();
    }

    public final void v4(A9.l lVar) {
        C1346t.f(lVar, "<set-?>");
        this.noticeSnackbarManager = lVar;
    }

    public final void w4(jp.tokyodisneyresort.portalapp.ui.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.radioNodeAdvertiseManager = aVar;
    }

    public void x4(androidx.appcompat.app.c cVar) {
        k9.g.a.b(this, cVar);
    }

    public final void y4() {
        G8.f fVar = this.requestWorker;
        if (fVar == null) {
            C1346t.w("requestWorker");
            fVar = null;
        }
        fVar.i();
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0
    public void z0(Activity activity, y0 y0Var, String str, String str2, p058ta.n nVar) {
        InterfaceC1272b0.a.a(this, activity, y0Var, str, str2, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z4() {
        if (((LocationState) Y2().getStore().b()).getIsInPark()) {
            startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, this, P9.j.RIDE_SHOT_SCAN, false, v7.f.a.O(), null, 20, null));
        } else {
            String string = getString(R.string.label_error_photo_scan_out_range_message);
            C1346t.e(string, "getString(...)");
            L8.Y.INSTANCE.d(string).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
        v7.f.a.j1((String) null);
    }
}
