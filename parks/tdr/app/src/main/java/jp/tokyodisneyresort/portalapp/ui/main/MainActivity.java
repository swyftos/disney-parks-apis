package jp.tokyodisneyresort.portalapp.ui.main;

import D8.LocationState;
import D8.User;
import I8.q0;
import Ka.l;
import L8.Y;
import L8.h0;
import L8.l0;
import L8.o0;
import O7.A0;
import O7.N;
import O7.y0;
import P7.a;
import Q4.n;
import Q4.r;
import Q7.b;
import U7.C1936n;
import U7.C1946s;
import U7.C1952v;
import U7.C1960z0;
import U7.q1;
import Ua.C0462d;
import Y8.ActivityReenterEvent;
import Y8.ActivityResultEvent;
import Y8.C0577c;
import Y8.C0578d;
import Y8.C0581g;
import Y8.DeepLinkStartServiceResultEvent;
import Y8.I;
import Y8.ShowBeforeLoginDialogEvent;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.B;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Q;
import androidx.fragment.app.o;
import androidx.lifecycle.u;
import androidx.viewpager.widget.ViewPager;
import com.deploygate.sdk.DeployGate;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import dagger.android.DispatchingAndroidInjector;
import io.realm.W;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.OlcOneIDException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;
import jp.tokyodisneyresort.portalapp.ui.main.my.SpotLightDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.BrazeRoutingActivity;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.C1279f;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.v0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p024ia.C0;
import p029k9.m;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p042o9.C1482i0;
import p042o9.Z1;
import p051r9.EnumC1573b;
import p051r9.IgnoredLoadingError;
import p051r9.O;
import p066w8.ActionCreate;
import p066w8.q;
import p070x8.C1830s1;
import p070x8.G1;
import p079za.G;
import p079za.InterfaceC1967g;
import p079za.s;
import x7.M;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002\u009b\u0002\b\u0007\u0018\u0000 ³\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0004´\u0002µ\u0002B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\rJ\u0019\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\rJ\u000f\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\rJ\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\rJ\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\rJ\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\rJ\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\rJ\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u000e2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b3\u00104J!\u00107\u001a\u0002062\u0006\u00105\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010\rJ\u000f\u0010:\u001a\u00020\u000eH\u0002¢\u0006\u0004\b:\u0010\rJ\u000f\u0010;\u001a\u00020\u000eH\u0002¢\u0006\u0004\b;\u0010\rJ\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u000206H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0002¢\u0006\u0004\b?\u0010\rJ\u000f\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010\rJ\u000f\u0010A\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010\rJ\u0019\u0010B\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bB\u0010%J\u000f\u0010C\u001a\u00020\u000eH\u0002¢\u0006\u0004\bC\u0010\rJ\u000f\u0010D\u001a\u00020\u000eH\u0002¢\u0006\u0004\bD\u0010\rJ\u000f\u0010E\u001a\u00020\u000eH\u0002¢\u0006\u0004\bE\u0010\rJ#\u0010J\u001a\b\u0012\u0004\u0012\u00020I0F2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0FH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000eH\u0002¢\u0006\u0004\bP\u0010\rJ\u0017\u0010S\u001a\n R*\u0004\u0018\u00010Q0QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000eH\u0002¢\u0006\u0004\bU\u0010\rJ)\u0010V\u001a\u0002062\u0006\u00105\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000eH\u0002¢\u0006\u0004\bZ\u0010\rJ\u0019\u0010]\u001a\u00020\u000e2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0014¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u000eH\u0014¢\u0006\u0004\b_\u0010\rJ\u000f\u0010`\u001a\u00020\u000eH\u0014¢\u0006\u0004\b`\u0010\rJ\u000f\u0010a\u001a\u00020\u000eH\u0014¢\u0006\u0004\ba\u0010\rJ\u000f\u0010b\u001a\u00020\u000eH\u0014¢\u0006\u0004\bb\u0010\rJ\u000f\u0010c\u001a\u00020\u000eH\u0014¢\u0006\u0004\bc\u0010\rJ\u000f\u0010d\u001a\u00020\u000eH\u0014¢\u0006\u0004\bd\u0010\rJ\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\be\u0010%J!\u0010f\u001a\u00020\u000e2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bf\u00104J)\u0010g\u001a\u00020\u000e2\u0006\u00105\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\bg\u0010hJ\u0011\u0010j\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bj\u0010kJ\u0015\u0010n\u001a\b\u0012\u0004\u0012\u00020m0lH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ-\u0010x\u001a\u00020\u000e2\u0006\u00105\u001a\u0002002\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s2\u0006\u0010w\u001a\u00020vH\u0017¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u000eH\u0007¢\u0006\u0004\bz\u0010\rJ\u000f\u0010{\u001a\u00020\u000eH\u0007¢\u0006\u0004\b{\u0010\rJ\u0017\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020|H\u0007¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u000eH\u0007¢\u0006\u0005\b\u0080\u0001\u0010\rJ\u0011\u0010\u0081\u0001\u001a\u00020\u000eH\u0007¢\u0006\u0005\b\u0081\u0001\u0010\rJ\u0019\u0010\u0082\u0001\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020|H\u0007¢\u0006\u0005\b\u0082\u0001\u0010\u007fJ\u0011\u0010\u0083\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0083\u0001\u0010\rJ&\u0010\u0088\u0001\u001a\u00020\u000e2\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020\u000e2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R.\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020m0l8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010o\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u009a\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R!\u0010\u009f\u0001\u001a\u00030\u009b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0097\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¤\u0001\u001a\u00030 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0097\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001f\u0010§\u0001\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¥\u0001\u0010\u0097\u0001\u001a\u0005\b¦\u0001\u0010kR!\u0010¬\u0001\u001a\u00030¨\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0097\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0019\u0010¯\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¾\u0001\u001a\u00030¸\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\b®\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010Æ\u0001\u001a\u00030¿\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Î\u0001\u001a\u00030Ç\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R*\u0010Ö\u0001\u001a\u00030Ï\u00018\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R+\u0010Ý\u0001\u001a\u0004\u0018\u00010t8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R(\u0010â\u0001\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÞ\u0001\u0010®\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\bá\u0001\u0010>R\u0019\u0010ã\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010®\u0001R\u001a\u0010ç\u0001\u001a\u00030ä\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R*\u0010ï\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R8\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010ð\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bá\u0001\u0010ò\u0001\u0012\u0005\b÷\u0001\u0010\r\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R*\u0010ÿ\u0001\u001a\u00030ù\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÙ\u0001\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R*\u0010\u0087\u0002\u001a\u00030\u0080\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002\"\u0006\b\u0085\u0002\u0010\u0086\u0002R*\u0010\u008f\u0002\u001a\u00030\u0088\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0002\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\"\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0093\u0002\u001a\u00030\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0019\u0010\u0096\u0002\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R*\u0010\u009a\u0002\u001a\u0002062\u0007\u0010\u0097\u0002\u001a\u0002068\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010®\u0001\u001a\u0006\b\u0099\u0002\u0010à\u0001R\u0018\u0010\u009e\u0002\u001a\u00030\u009b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010 \u0002\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010®\u0001R(\u0010¤\u0002\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b¡\u0002\u0010®\u0001\u001a\u0006\b¢\u0002\u0010à\u0001\"\u0005\b£\u0002\u0010>R)\u0010ª\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¦\u00020¥\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002R\u001e\u0010®\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0«\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R\u0018\u0010²\u0002\u001a\u00030¯\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b°\u0002\u0010±\u0002¨\u0006¶\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "LI8/q0;", "Ld7/b;", "Lk9/m;", "Ljp/tokyodisneyresort/portalapp/ui/main/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d;", "LM8/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/c;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "Lia/C0;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/d$c;", "Ljp/tokyodisneyresort/portalapp/ui/main/a;", "<init>", "()V", "Lza/G;", "T5", "c8", "Ljp/tokyodisneyresort/portalapp/ui/main/c$k$a;", "reason", "R5", "(Ljp/tokyodisneyresort/portalapp/ui/main/c$k$a;)V", "S7", "M7", "s6", "n7", "V7", "W7", "q6", "k7", "p6", "j7", "h7", "s7", "r7", "Landroid/content/Intent;", "intent", "p7", "(Landroid/content/Intent;)V", "q7", "t7", "u7", "v7", "o7", "w7", "G7", "Ljp/tokyodisneyresort/portalapp/ui/main/b;", "c6", "()Ljp/tokyodisneyresort/portalapp/ui/main/b;", "", "resultCode", "data", "m7", "(ILandroid/content/Intent;)V", "requestCode", "", "t6", "(ILandroid/content/Intent;)Z", "A7", "B7", "I7", "shouldAnimate", "l7", "(Z)V", "Y7", "J7", "Z5", "P5", "H7", "w6", "D7", "", "Lr9/a;", "ignoredLoadingErrors", "Lw8/b;", "l6", "(Ljava/util/List;)Ljava/util/List;", "LP7/a;", "facility", "L7", "(LP7/a;)V", "x7", "LTb/h;", "kotlin.jvm.PlatformType", "e8", "()LTb/h;", "h8", "N5", "(IILandroid/content/Intent;)Z", "Q5", "(I)V", "b6", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onRestart", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onNewIntent", "onActivityReenter", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/DispatchingAndroidInjector;", "", "H5", "()Ldagger/android/DispatchingAndroidInjector;", "LQ4/k;", "w", "()LQ4/k;", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "W5", "z6", "LSb/a;", "request", "A6", "(LSb/a;)V", "X5", "B6", "C6", "F", "LM8/d;", "serviceType", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "O", "(LM8/d;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "J0", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "Ldagger/android/DispatchingAndroidInjector;", "d6", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lx7/M;", "G", "Lx7/M;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout;", "H", "Lza/k;", "o6", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout;", "video", "Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView;", "I", "e6", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView;", "appearAnimationView", "Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/ParkSelectImageView;", "J", "j6", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/ParkSelectImageView;", "parkSelectImageView", "V", "i6", "overlay", "Landroid/widget/TextView;", "W", "k6", "()Landroid/widget/TextView;", "requireApiFetchSkipButton", "X", "Z", "fetchSkipButtonHasFadeOut", "LQ4/d;", "Y", "LQ4/d;", "A0", "()LQ4/d;", "L", "(LQ4/d;)V", "fusedLocationClient", "Lk9/m$b;", "Lk9/m$b;", "n0", "()Lk9/m$b;", "e0", "(Lk9/m$b;)V", "locationCallBack", "Lcom/google/android/gms/location/LocationRequest;", "i0", "Lcom/google/android/gms/location/LocationRequest;", "d0", "()Lcom/google/android/gms/location/LocationRequest;", "N", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "LQ4/m;", "j0", "LQ4/m;", "R0", "()LQ4/m;", "h0", "(LQ4/m;)V", "locationSettingsRequest", "LQ4/r;", "k0", "LQ4/r;", "m", "()LQ4/r;", "K", "(LQ4/r;)V", "settingsClient", "l0", "Ljava/lang/String;", "r0", "()Ljava/lang/String;", "M0", "(Ljava/lang/String;)V", "tpsDeepLinkQuery", "m0", "v6", "()Z", "q0", "isTpsShown", "isActivityReenter", "Lic/b;", "o0", "Lic/b;", "subscriptions", "Lx8/s1;", "p0", "Lx8/s1;", "g6", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Lw8/q;", "LD8/u;", "Lw8/q;", "h6", "()Lw8/q;", "setLocationDispatcher", "(Lw8/q;)V", "getLocationDispatcher$annotations", "locationDispatcher", "Lw8/d;", "Lw8/d;", "f6", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "s0", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "n6", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;)V", "sharedStore", "Lx8/G1;", "t0", "Lx8/G1;", "m6", "()Lx8/G1;", "setSharedActionCreator", "(Lx8/G1;)V", "sharedActionCreator", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity$b;", "u0", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity$b;", "fragmentHandler", "v0", "LTb/h;", "requiredApiCachesCheckSubscription", "value", "w0", "u6", "isParkSelectionReady", "jp/tokyodisneyresort/portalapp/ui/main/MainActivity$e", "x0", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity$e;", "deployGateCallback", "y0", "needsInitialize", "z0", "Z2", "setNeedFetchWhenMobileOrderCancel", "needFetchWhenMobileOrderCancel", "Landroidx/lifecycle/u;", "LQ7/b;", "Landroidx/lifecycle/u;", "W2", "()Landroidx/lifecycle/u;", "deepLinkStartServiceResultObserver", "Lkotlin/Function0;", "B0", "LKa/a;", "startLoadingRunnable", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "O0", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "videoState", "C0", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MainActivity extends q0 implements d7.b, m, jp.tokyodisneyresort.portalapp.ui.main.b.InterfaceC0120b, jp.tokyodisneyresort.portalapp.ui.entryrequest.d, M8.b.InterfaceC0030b, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c, InterfaceC1272b0, C0, jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c, a {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private M binding;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private boolean fetchSkipButtonHasFadeOut;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public Q4.d fusedLocationClient;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public m.b locationCallBack;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public LocationRequest locationRequest;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public Q4.m locationSettingsRequest;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public r settingsClient;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private String tpsDeepLinkQuery;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private boolean isTpsShown;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private boolean isActivityReenter;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    @o7.a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    @o7.a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    @o7.a
    public MainScreenStore sharedStore;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    @o7.a
    public G1 sharedActionCreator;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private Tb.h requiredApiCachesCheckSubscription;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private boolean isParkSelectionReady;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private boolean needsInitialize;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    private boolean needFetchWhenMobileOrderCancel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final p079za.k video = C1287j.d(this, R.id.video);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final p079za.k appearAnimationView = C1287j.d(this, R.id.animation_view);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final p079za.k parkSelectImageView = C1287j.d(this, R.id.park_select_image);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final p079za.k overlay = C1287j.d(this, R.id.overlay);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final p079za.k requireApiFetchSkipButton = C1287j.d(this, R.id.skip_text);

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private final b fragmentHandler = new b();

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private final e deployGateCallback = new e();

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private final u<Q7.b> deepLinkStartServiceResultObserver = new u() { // from class: o9.I
        public final void b(Object obj) {
            MainActivity.U5(this.a, (b) obj);
        }
    };

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    private final Ka.a<G> startLoadingRunnable = new Ka.a() { // from class: o9.U
        @Override // Ka.a
        public final Object invoke() {
            return MainActivity.R7(this.a);
        }
    };

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity$b;", "Ljp/tokyodisneyresort/portalapp/utils/v0;", "<init>", "()V", "Landroid/os/Message;", "message", "Lza/G;", "b", "(Landroid/os/Message;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "c", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "getActivity", "()Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;)V", "activity", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends v0 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private MainActivity activity;

        @Override // jp.tokyodisneyresort.portalapp.utils.v0
        protected void b(Message message) {
            C1346t.f(message, "message");
            MainActivity mainActivity = this.activity;
            if (mainActivity != null) {
                int i = message.what;
                if (i == 0) {
                    mainActivity.B7();
                    return;
                }
                if (i == 1) {
                    mainActivity.A7();
                    return;
                }
                if (i == 3) {
                    mainActivity.I7();
                } else {
                    if (i != 4) {
                        return;
                    }
                    Object obj = message.obj;
                    C1346t.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    mainActivity.l7(((Boolean) obj).booleanValue());
                }
            }
        }

        public final void d(MainActivity mainActivity) {
            this.activity = mainActivity;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE_WITH_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.UNNEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[M8.d.values().length];
            try {
                iArr2[M8.d.STANDBY_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[M8.d.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[M8.d.PREMIER_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[EnumC1573b.values().length];
            try {
                iArr3[EnumC1573b.RESERVED_DATA_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[EnumC1573b.TICKETS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC1573b.ENTRY_REQUEST_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC1573b.STANDBY_PASS_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC1573b.ONLINE_PHOTO_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC1573b.REQUEST_URL_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC1573b.MOBILE_ORDER_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[EnumC1573b.OTHER_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            c = iArr3;
            int[] iArr4 = new int[T7.h.values().length];
            try {
                iArr4[T7.h.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[T7.h.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[T7.h.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[T7.h.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[T7.h.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[T7.h.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/MainActivity$d", "LQ4/k;", "Lcom/google/android/gms/location/LocationResult;", "locationResult", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends Q4.k {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(MainActivity mainActivity, n nVar) {
            q.g(mainActivity.h6(), new Ka.a[]{mainActivity.g6().l()}, null, null, 6, null);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(MainActivity mainActivity, Exception it) {
            C1346t.f(it, "it");
            q.g(mainActivity.h6(), new Ka.a[]{mainActivity.g6().j()}, null, null, 6, null);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.main.MainActivity] */
        /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Activity, jp.tokyodisneyresort.portalapp.ui.main.MainActivity] */
        public void a(LocationAvailability locationAvailability) {
            C1346t.f(locationAvailability, "locationAvailability");
            if (locationAvailability.h()) {
                return;
            }
            X4.j jVarH = MainActivity.this.m().h(MainActivity.this.R0());
            final ?? r0 = MainActivity.this;
            final l lVar = new l() { // from class: o9.d0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return MainActivity.d.f(r0, (n) obj);
                }
            };
            X4.j jVarH2 = jVarH.h((Activity) r0, new X4.g() { // from class: o9.e0
                public final void onSuccess(Object obj) {
                    MainActivity.d.g(lVar, obj);
                }
            });
            final ?? r3 = MainActivity.this;
            jVarH2.e((Activity) r3, new X4.f() { // from class: o9.f0
                public final void b(Exception exc) {
                    MainActivity.d.h(r3, exc);
                }
            });
        }

        public void b(LocationResult locationResult) {
            C1346t.f(locationResult, "locationResult");
            Location locationH = locationResult.h();
            if (locationH != null) {
                MainActivity mainActivity = MainActivity.this;
                q.g(mainActivity.h6(), new Ka.a[]{mainActivity.g6().n(new LatLng(locationH.getLatitude(), locationH.getLongitude()))}, null, null, 6, null);
            } else {
                MainActivity mainActivity2 = MainActivity.this;
                q.g(mainActivity2.h6(), new Ka.a[]{mainActivity2.g6().l()}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.ui.main.MainActivity$getRetryActions$1$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements l<Ca.e<? super p066w8.a>, Object> {
        int j;

        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/MainActivity$f$a", "Lw8/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements p066w8.a {
            a() {
            }
        }

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new a();
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/MainActivity$g", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends B {
        g() {
            super(true);
        }

        public void handleOnBackPressed() {
            jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = MainActivity.this.c6();
            if (bVarC6 == null) {
                MainActivity.this.finish();
                return;
            }
            androidx.appcompat.app.c cVar = MainActivity.this;
            if (bVarC6.o1()) {
                bVarC6.K1();
            } else {
                cVar.moveTaskToBack(true);
            }
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class h implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        h(l function) {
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
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class i implements Ka.a<G> {
        i() {
        }

        public final void a() {
            MainActivity.this.supportStartPostponedEnterTransition();
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.a;
        }
    }

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p066w8.d.c(MainActivity.this.f6(), new ActionCreate[]{MainActivity.this.m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.a.b)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A7() {
        getSupportFragmentManager().r().p(R.id.container, O.INSTANCE.a()).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B7() {
        Q qR = getSupportFragmentManager().r();
        int i2 = R.id.container;
        jp.tokyodisneyresort.portalapp.ui.main.b bVarA = jp.tokyodisneyresort.portalapp.ui.main.b.INSTANCE.a();
        bVarA.z2(new Ka.a() { // from class: o9.w
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.C7(this.a);
            }
        });
        G g2 = G.a;
        qR.p(i2, bVarA).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C7(MainActivity mainActivity) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.f.b)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D6(int i2, int i3, Intent intent) {
        X8.a.a.b(new ActivityResultEvent(i2, i3, intent));
        return G.a;
    }

    private final void D7() {
        Y.INSTANCE.b(new l() { // from class: o9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.E7(this.a, (Y.a) obj);
            }
        }).N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E6(MainActivity mainActivity, SpotLightDetailActivity.SpotlightSerializable bVar, Long l) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().D(bVar.getFacilityCode(), bVar.getFacilityCategory())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G E7(MainActivity mainActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(mainActivity.getString(R.string.label_dialog_oneid_sdk_error_title));
        build.f(mainActivity.getString(R.string.label_dialog_oneid_sdk_error_message));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G G6(MainActivity mainActivity, y0 y0Var, Long l) {
        InterfaceC1272b0.a.d(mainActivity, mainActivity, y0Var, null, null, ta.n.c.b, 12, null);
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void G7() {
        if (getIsTpsShown()) {
            return;
        }
        v7.f fVar = v7.f.a;
        if (fVar.L() == null && fVar.n() == null && !getIntent().hasExtra("key_from_notification") && v8.b.a.r()) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().F()}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H7() {
        Long l = (Long) n6().d0().e();
        if (l != null) {
            Date date = new Date(System.currentTimeMillis() - l.longValue());
            int i2 = R.string.label_debug_app_start_time;
            String string = getString(R.string.label_minute);
            C1346t.e(string, "getString(...)");
            Integer numValueOf = Integer.valueOf(Integer.parseInt(jp.tokyodisneyresort.portalapp.utils.M.a(date, string)));
            String string2 = getString(R.string.label_second);
            C1346t.e(string2, "getString(...)");
            String string3 = getString(i2, numValueOf, Integer.valueOf(Integer.parseInt(jp.tokyodisneyresort.portalapp.utils.M.a(date, string2))));
            C1346t.e(string3, "getString(...)");
            d3().f(new A9.a.DebugAppStartTimeNotice(null, string3, null, 5, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I6(int i2, int i3, Intent intent, Long l) {
        X8.a.a.b(new ActivityResultEvent(i2, i3, intent));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void I7() {
        if (getSupportFragmentManager().n0("TutorialFragment") != null) {
            return;
        }
        p067w9.c cVarA = p067w9.c.INSTANCE.a();
        X1.l lVar = new X1.l(80);
        lVar.g0(U7.a.b(this));
        cVarA.setEnterTransition(lVar);
        getSupportFragmentManager().r().c(R.id.tutorial_container, cVarA, "TutorialFragment").i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void J7() {
        o6().setVisibility(8);
        o6().k();
        e6().setVisibility(8);
        j6().setVisibility(0);
        j6().setImageResource(v7.f.a.a() == a8.e.h ? R.drawable.splash_select_area_nighttime_still : R.drawable.splash_select_area_still);
        j6().setOnParkSelectListener(new l() { // from class: o9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.K7(this.a, (N) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K6(MainActivity mainActivity, o0 o0Var) {
        if (o0Var != null) {
            p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().H()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K7(MainActivity mainActivity, N parkType) {
        C1346t.f(parkType, "parkType");
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(new jp.tokyodisneyresort.portalapp.ui.main.c.ParkSelected(parkType))}, null, null, 6, null);
        new Handler(Looper.getMainLooper()).postDelayed(mainActivity.new k(), 1000L);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G L6(final MainActivity mainActivity, final SpotlightResponse spotlightResponse) {
        o0 o0Var = (o0) mainActivity.n6().l0().e();
        if (o0Var == null) {
            return G.a;
        }
        o oVarA = new l0.a(o0Var).a(new l() { // from class: o9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.M6(spotlightResponse, (l0.a) obj);
            }
        });
        oVarA.o(new l() { // from class: o9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.N6(this.a, spotlightResponse, (o0) obj);
            }
        });
        o oVar = oVarA instanceof o ? oVarA : null;
        if (oVar != null) {
            oVar.N(mainActivity.getSupportFragmentManager(), "TakeOverDialogFragment");
        }
        mainActivity.X2().F1(o0Var);
        w7.d.a.r(mainActivity, o0Var);
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void L7(P7.a facility) {
        Integer num;
        T7.h hVarE = C1952v.e(facility);
        switch (c.d[hVarE.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                num = 1025;
                break;
            case 3:
            case 4:
            case 5:
                num = 1009;
                break;
            case 6:
                num = null;
                break;
            default:
                return;
        }
        Integer num2 = num;
        Intent intentB = DetailActivity.Companion.b(DetailActivity.INSTANCE, this, facility.getId(), hVarE, false, null, false, false, ta.n.e.b, 120, null);
        if (num2 != null) {
            startActivityForResult(intentB, num2.intValue());
        } else {
            startActivity(intentB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M6(SpotlightResponse spotlightResponse, l0.a build) {
        W wK;
        C1346t.f(build, "$this$build");
        if (spotlightResponse == null || (wK = spotlightResponse.Zm()) == null) {
            wK = C1321q.k();
        }
        build.b(wK);
        return G.a;
    }

    private final void M7() {
        o6().y(new Ka.a() { // from class: o9.s
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.N7(this.a);
            }
        }, new Ka.a() { // from class: o9.t
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.O7(this.a);
            }
        });
    }

    private final boolean N5(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1 && (requestCode == 1000 || requestCode == 1026)) {
            String stringExtra = data != null ? data.getStringExtra("key_result_selected_use_date") : null;
            ArrayList<String> stringArrayListExtra = data != null ? data.getStringArrayListExtra("key_result_selected_ticket_nos") : null;
            if (stringExtra != null && stringArrayListExtra != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G N6(MainActivity mainActivity, SpotlightResponse spotlightResponse, o0 takeOverType) {
        W wZm;
        Object next;
        C1346t.f(takeOverType, "takeOverType");
        w7.d.a.b(mainActivity, takeOverType);
        if (spotlightResponse != null && (wZm = spotlightResponse.Zm()) != null) {
            Iterator it = wZm.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Spotlight) next).dn() != takeOverType.getSpotlightIdentifier());
            Spotlight spotlight = (Spotlight) next;
            if (spotlight != null) {
                mainActivity.startActivityForResult(SpotLightDetailActivity.INSTANCE.a(mainActivity, spotlight, true), 1016);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N7(MainActivity mainActivity) {
        if (C1346t.a(mainActivity.n6().k0().e(), Boolean.TRUE) || C1346t.a(mainActivity.n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.C0123c.b)) {
            mainActivity.s6();
            if (mainActivity.k6().getVisibility() == 0) {
                mainActivity.b6();
            }
        } else {
            mainActivity.M7();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O6(final MainActivity mainActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        PremierAccessMasterV3 premierAccessMasterV3 = (PremierAccessMasterV3) qVar.a();
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().r()}, null, null, 6, null);
        if (premierAccessMasterV3 == null || bVar == null) {
            return G.a;
        }
        mainActivity.F7(premierAccessMasterV3, new Ka.a() { // from class: o9.z
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.P6(this.a, bVar);
            }
        }, mainActivity.getSupportFragmentManager(), bVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O7(MainActivity mainActivity) {
        if (C1346t.a(mainActivity.n6().k0().e(), Boolean.TRUE) || C1346t.a(mainActivity.n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.C0123c.b)) {
            mainActivity.s6();
            if (mainActivity.k6().getVisibility() == 0) {
                mainActivity.b6();
            }
        } else {
            Handler handler = new Handler(Looper.getMainLooper());
            final Ka.a<G> aVar = mainActivity.startLoadingRunnable;
            handler.removeCallbacks(new Runnable() { // from class: o9.Q
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.P7(aVar);
                }
            });
            final Ka.a<G> aVar2 = mainActivity.startLoadingRunnable;
            handler.postDelayed(new Runnable() { // from class: o9.S
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.Q7(aVar2);
                }
            }, 3000L);
        }
        return G.a;
    }

    private final void P5(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("key_online_check_in_receipt_no") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("key_online_check_in_hotel_code") : null;
        if (stringExtra == null || stringExtra2 == null) {
            return;
        }
        p066w8.d.c(f6(), new ActionCreate[]{m6().G(stringExtra, stringExtra2)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P6(MainActivity mainActivity, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        mainActivity.startActivityForResult(PremierAccessActivity.Companion.b(PremierAccessActivity.INSTANCE, mainActivity, bVar, null, 4, null), 1022);
        M8.b bVarN0 = mainActivity.getSupportFragmentManager().n0("CategorySelectBottomSheetDialogFragment");
        if (bVarN0 != null) {
            M8.b bVar2 = bVarN0 instanceof M8.b ? bVarN0 : null;
            if (bVar2 != null) {
                bVar2.w();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P7(Ka.a aVar) {
        aVar.invoke();
    }

    private final void Q5(int resultCode) {
        v7.f fVar = v7.f.a;
        if (fVar.r0() && resultCode != -1) {
            X8.a.a.b(I.a);
        }
        fVar.D1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q6(final MainActivity mainActivity, final B8.b it) {
        C1346t.f(it, "it");
        if (!C1346t.a(it.getErrorTag(), "error_tag_tps_token") && !C1346t.a(it.getErrorTag(), "error_tag_braze_facility_detail")) {
            if (!C1946s.O(it.getError()) || C1346t.a(mainActivity.n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.a.b)) {
                K.s(mainActivity, it.getError(), new Ka.a() { // from class: o9.B
                    @Override // Ka.a
                    public final Object invoke() {
                        return MainActivity.R6();
                    }
                }, new Ka.a() { // from class: o9.C
                    @Override // Ka.a
                    public final Object invoke() {
                        return MainActivity.S6(this.a, it);
                    }
                }, null, null, false, 112, null);
            } else {
                p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().L(C1321q.e(new IgnoredLoadingError(it.getError(), EnumC1573b.OTHER_ERROR)))}, null, null, 6, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q7(Ka.a aVar) {
        aVar.invoke();
    }

    private final void R5(jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a reason) {
        v7.f.a.n1(false);
        int i2 = c.a[reason.ordinal()];
        if (i2 == 1) {
            X2().P1();
            Message messageObtainMessage = this.fragmentHandler.obtainMessage(4, Boolean.TRUE);
            C1346t.e(messageObtainMessage, "obtainMessage(...)");
            this.fragmentHandler.sendMessage(messageObtainMessage);
            return;
        }
        if (i2 == 2) {
            X2().P1();
            Message messageObtainMessage2 = this.fragmentHandler.obtainMessage(4, Boolean.FALSE);
            C1346t.e(messageObtainMessage2, "obtainMessage(...)");
            this.fragmentHandler.sendMessage(messageObtainMessage2);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            X2().Q1();
            Message messageObtainMessage3 = this.fragmentHandler.obtainMessage(4, Boolean.TRUE);
            C1346t.e(messageObtainMessage3, "obtainMessage(...)");
            this.fragmentHandler.sendMessage(messageObtainMessage3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R6() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R7(MainActivity mainActivity) {
        mainActivity.M7();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S6(MainActivity mainActivity, B8.b bVar) {
        p066w8.d dVarF6 = mainActivity.f6();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarF6, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    private final void S7() {
        o6().x(new Ka.a() { // from class: o9.O
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.T7(this.a);
            }
        });
        b bVar = this.fragmentHandler;
        bVar.sendMessage(bVar.obtainMessage(1));
    }

    private final void T5() {
        p066w8.d.c(f6(), new ActionCreate[]{m6().P(v7.f.a.U() ? jp.tokyodisneyresort.portalapp.ui.main.c.l.b : new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.UNNEEDED))}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T6(List it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T7(MainActivity mainActivity) {
        mainActivity.M7();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U5(MainActivity mainActivity, final Q7.b bVar) {
        if (bVar == null) {
            return;
        }
        p066w8.d.c(mainActivity.O2(), new ActionCreate[]{mainActivity.S2().k()}, null, null, 6, null);
        if (C1346t.a(bVar, Q7.b.a.a)) {
            return;
        }
        Ka.a<G> aVar = new Ka.a() { // from class: o9.y
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.V5(bVar);
            }
        };
        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = mainActivity.c6();
        if (bVarC6 != null) {
            bVarC6.A3(p058ta.h.c, 4L, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G U6(final MainActivity mainActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        StandbyPassCategory standbyPassCategory = (StandbyPassCategory) qVar.a();
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) qVar.b();
        FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.e(mainActivity, mainActivity, 1013, standbyPassCategory, supportFragmentManager, bVar, null, new Ka.a() { // from class: o9.v
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.V6(this.a);
            }
        }, 32, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V5(Q7.b bVar) {
        X8.a.a.b(new DeepLinkStartServiceResultEvent(bVar));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V6(MainActivity mainActivity) {
        M8.b bVarN0 = mainActivity.getSupportFragmentManager().n0("CategorySelectBottomSheetDialogFragment");
        if (bVarN0 != null) {
            M8.b bVar = bVarN0 instanceof M8.b ? bVarN0 : null;
            if (bVar != null) {
                bVar.w();
            }
        }
        return G.a;
    }

    private final void V7() {
        b bVar = this.fragmentHandler;
        bVar.sendMessage(bVar.obtainMessage(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G W6(MainActivity mainActivity, Restaurant restaurant) {
        if (restaurant != null) {
            mainActivity.startActivityForResult(DetailActivity.Companion.b(DetailActivity.INSTANCE, mainActivity, restaurant.getId(), T7.h.e, false, restaurant.K6(), false, false, ta.n.c.b, 104, null), 1043);
        }
        return G.a;
    }

    private final void W7() {
        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = c6();
        if (bVarC6 == null) {
            return;
        }
        jp.tokyodisneyresort.portalapp.ui.main.map.c cVarE1 = bVarC6.E1();
        List<com.google.android.gms.maps.model.f> listF1 = bVarC6.F1();
        e6().setOnCompletionListener(new Ka.a() { // from class: o9.P
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.X7(this.a);
            }
        });
        e6().g(((LocationState) Y2().getStore().b()).getIsInPark(), cVarE1, listF1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X6(MainActivity mainActivity, AttractionV2 attractionV2) {
        if (attractionV2 != null) {
            mainActivity.startActivityForResult(DetailActivity.Companion.b(DetailActivity.INSTANCE, mainActivity, attractionV2.getId(), T7.h.b, false, attractionV2.K6(), false, false, ta.n.c.b, 104, null), 1043);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X7(MainActivity mainActivity) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.g.b)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y6(MainActivity mainActivity, P7.a facility) {
        C1346t.f(facility, "facility");
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().p()}, null, null, 6, null);
        mainActivity.L7(facility);
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y7() {
        if (u8.b.c.e(this, o6().getDayNight())) {
            o6().z(new Ka.a() { // from class: o9.H
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.Z7(this.a);
                }
            });
            o6().setOnParkSelectListener(new l() { // from class: o9.J
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return MainActivity.a8(this.a, (N) obj);
                }
            });
            o6().setOnCompletionListener(new Ka.a() { // from class: o9.K
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.b8(this.a);
                }
            });
        } else {
            o6().l();
            J7();
        }
        w7.d.a.k(this, w7.b.P0);
    }

    private final void Z5() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o9.T
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.a6(this.a);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z6(final MainActivity mainActivity, p079za.q qVar) {
        boolean zBooleanValue = ((Boolean) qVar.a()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) qVar.b()).booleanValue();
        jp.tokyodisneyresort.portalapp.ui.main.c cVar = (jp.tokyodisneyresort.portalapp.ui.main.c) mainActivity.n6().q0().e();
        if (cVar != null && cVar.a(jp.tokyodisneyresort.portalapp.ui.main.c.f.b)) {
            return G.a;
        }
        TextView textViewK6 = mainActivity.k6();
        if (zBooleanValue && !zBooleanValue2 && textViewK6.getVisibility() != 0) {
            mainActivity.fetchSkipButtonHasFadeOut = false;
            q1.j(textViewK6);
        }
        textViewK6.setOnClickListener(new View.OnClickListener() { // from class: o9.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.a7(this.a, view);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z7(MainActivity mainActivity) {
        mainActivity.J7();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a6(MainActivity mainActivity) {
        q1.k(mainActivity.i6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a7(MainActivity mainActivity, View view) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().N()}, null, null, 6, null);
        mainActivity.b6();
        mainActivity.X2().y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a8(MainActivity mainActivity, N parkType) {
        C1346t.f(parkType, "parkType");
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(new jp.tokyodisneyresort.portalapp.ui.main.c.ParkSelected(parkType))}, null, null, 6, null);
        return G.a;
    }

    private final void b6() {
        if (this.fetchSkipButtonHasFadeOut) {
            return;
        }
        this.fetchSkipButtonHasFadeOut = true;
        q1.k(k6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G b7(final MainActivity mainActivity, boolean z) {
        jp.tokyodisneyresort.portalapp.ui.main.c cVar = (jp.tokyodisneyresort.portalapp.ui.main.c) mainActivity.n6().q0().e();
        if (cVar == null || !z) {
            return G.a;
        }
        if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.m) {
            mainActivity.needsInitialize = false;
            p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().I()}, null, null, 6, null);
            p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().O(System.currentTimeMillis())}, null, null, 6, null);
            if (Build.VERSION.SDK_INT >= 33) {
                C1482i0.b(mainActivity);
            } else if (C1346t.a(mainActivity.n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.m.b)) {
                p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.j.b)}, null, null, 6, null);
            }
        } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.j) {
            C1482i0.a(mainActivity);
        } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.e) {
            mainActivity.S7();
            mainActivity.Z5();
        } else if (C1346t.a(cVar, jp.tokyodisneyresort.portalapp.ui.main.c.b.b)) {
            mainActivity.T5();
        } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.l) {
            mainActivity.c8();
        } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded) {
            mainActivity.R5(((jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded) cVar).getReason());
        } else if (!(cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.C0123c)) {
            if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.f) {
                mainActivity.X2().w1("Splash");
                w7.d.a.k(mainActivity, w7.b.O0);
                mainActivity.o6().setOnParkSelectionReady(new l() { // from class: o9.A
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return MainActivity.c7(this.a, ((Boolean) obj).booleanValue());
                    }
                });
                mainActivity.Y7();
                mainActivity.y4();
                mainActivity.C0(mainActivity, mainActivity.getIntent());
                mainActivity.t7();
                mainActivity.u7();
                mainActivity.v7();
                mainActivity.w7();
            } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.ParkSelected) {
                jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = mainActivity.c6();
                if (bVarC6 != null) {
                    bVarC6.t2(((jp.tokyodisneyresort.portalapp.ui.main.c.ParkSelected) cVar).getParkType());
                }
            } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.i) {
                mainActivity.W7();
                w7.d.a.k(mainActivity, w7.b.b);
            } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.g) {
                mainActivity.q6();
                mainActivity.k7();
            } else if (cVar instanceof jp.tokyodisneyresort.portalapp.ui.main.c.a) {
                if (mainActivity.needsInitialize) {
                    return G.a;
                }
                jp.tokyodisneyresort.portalapp.ui.main.b bVarC7 = mainActivity.c6();
                if (bVarC7 != null) {
                    bVarC7.O1();
                }
                mainActivity.q6();
                mainActivity.G7();
                mainActivity.K5(mainActivity, mainActivity.getIntent());
                mainActivity.P5(mainActivity.getIntent());
                mainActivity.J5(mainActivity.getIntent());
                mainActivity.M5(mainActivity.getIntent());
                mainActivity.L5(mainActivity.getIntent());
                mainActivity.O5(mainActivity.getIntent());
                mainActivity.I5(mainActivity, mainActivity.getIntent());
                mainActivity.x7();
                mainActivity.h8();
                w7.d.a.k(mainActivity, w7.b.c);
                mainActivity.w6();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b8(MainActivity mainActivity) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.i.b)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jp.tokyodisneyresort.portalapp.ui.main.b c6() {
        Fragment fragmentM0 = getSupportFragmentManager().m0(R.id.container);
        if (fragmentM0 instanceof jp.tokyodisneyresort.portalapp.ui.main.b) {
            return (jp.tokyodisneyresort.portalapp.ui.main.b) fragmentM0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c7(MainActivity mainActivity, boolean z) throws UnsupportedEncodingException {
        mainActivity.isParkSelectionReady = true;
        mainActivity.p6();
        return G.a;
    }

    private final void c8() {
        X2().O1();
        b bVar = this.fragmentHandler;
        bVar.sendMessage(bVar.obtainMessage(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G d7(MainActivity mainActivity, SmartKeyRealmObject smartKeyRealmObject) {
        if (smartKeyRealmObject != null) {
            mainActivity.startActivityForResult(OnlineCheckInActivity.INSTANCE.a(mainActivity, smartKeyRealmObject.getId(), null), 1201);
        }
        return G.a;
    }

    private final AppearAnimationView e6() {
        return (AppearAnimationView) this.appearAnimationView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e7(String str) {
        if (str != null) {
            C1277e.a.m(str);
        }
        C1277e.a.l();
        return G.a;
    }

    private final Tb.h e8() {
        Tb.c cVarF = X8.a.a.a(C0577c.class).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final l lVar = new l() { // from class: o9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.f8(this.a, (C0577c) obj);
            }
        };
        return cVarF.v(new Xb.b() { // from class: o9.E
            @Override // Xb.b
            public final void a(Object obj) {
                MainActivity.g8(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f7(MainActivity mainActivity, N n) {
        mainActivity.o6().setCurrentPark(n);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f8(MainActivity mainActivity, C0577c c0577c) {
        p066w8.d.c(mainActivity.f6(), new ActionCreate[]{mainActivity.m6().o()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g7(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g8(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void h7() {
        if (v7.f.a.n() != null) {
            Ka.a<G> aVar = new Ka.a() { // from class: o9.x
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.i7();
                }
            };
            jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = c6();
            if (bVarC6 != null) {
                bVarC6.A3(p058ta.h.c, 4L, aVar);
            }
        }
    }

    private final void h8() {
        Tb.h hVar = this.requiredApiCachesCheckSubscription;
        Tb.h hVar2 = null;
        if (hVar == null) {
            C1346t.w("requiredApiCachesCheckSubscription");
            hVar = null;
        }
        if (hVar.b()) {
            return;
        }
        Tb.h hVar3 = this.requiredApiCachesCheckSubscription;
        if (hVar3 == null) {
            C1346t.w("requiredApiCachesCheckSubscription");
        } else {
            hVar2 = hVar3;
        }
        hVar2.d();
    }

    private final View i6() {
        return (View) this.overlay.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i7() {
        X8.a.a.b(new C0581g());
        return G.a;
    }

    private final ParkSelectImageView j6() {
        return (ParkSelectImageView) this.parkSelectImageView.getValue();
    }

    private final void j7() {
        if (v7.f.a.L() != null) {
            X8.a.a.b(new C0578d());
        }
    }

    private final TextView k6() {
        return (TextView) this.requireApiFetchSkipButton.getValue();
    }

    private final void k7() {
        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = c6();
        if (bVarC6 != null) {
            bVarC6.o2();
        }
        p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.a.b)}, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<ActionCreate> l6(List<IgnoredLoadingError> ignoredLoadingErrors) {
        ArrayList arrayList = new ArrayList(C1321q.v(ignoredLoadingErrors, 10));
        Iterator<T> it = ignoredLoadingErrors.iterator();
        while (it.hasNext()) {
            ActionCreate actionCreateU = null;
            switch (c.c[((IgnoredLoadingError) it.next()).getType().ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
                    if (loginSession != null && loginSession.f()) {
                        actionCreateU = m6().u(this);
                    }
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    G1 g1M6 = m6();
                    Z7.g loginSession2 = ((User) g3().getUserStore().b()).getLoginSession();
                    actionCreateU = g1M6.y(loginSession2 != null ? loginSession2.f() : false);
                    break;
                case 3:
                    Z7.g loginSession3 = ((User) g3().getUserStore().b()).getLoginSession();
                    if (loginSession3 != null && loginSession3.f()) {
                        actionCreateU = m6().t();
                    }
                    break;
                case 4:
                    Z7.g loginSession4 = ((User) g3().getUserStore().b()).getLoginSession();
                    if (loginSession4 != null && loginSession4.f()) {
                        actionCreateU = m6().x();
                    }
                    break;
                case 5:
                    Z7.g loginSession5 = ((User) g3().getUserStore().b()).getLoginSession();
                    if (loginSession5 != null && loginSession5.f()) {
                        actionCreateU = m6().w();
                    }
                    break;
                case 6:
                    actionCreateU = m6().A();
                    break;
                case 7:
                    Z7.g loginSession6 = ((User) g3().getUserStore().b()).getLoginSession();
                    if (loginSession6 != null && loginSession6.f()) {
                        actionCreateU = m6().v();
                    }
                    break;
                case 8:
                    actionCreateU = new ActionCreate(new f(null));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(actionCreateU);
        }
        return C1321q.i0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l7(boolean shouldAnimate) {
        Fragment fragmentN0 = getSupportFragmentManager().n0("TutorialFragment");
        if (fragmentN0 == null) {
            return;
        }
        if (shouldAnimate) {
            X1.l lVar = new X1.l(80);
            lVar.g0(U7.a.b(this));
            fragmentN0.setExitTransition(lVar);
        }
        getSupportFragmentManager().r().o(fragmentN0).i();
    }

    private final void m7(int resultCode, Intent data) {
        ViewPager viewPagerFindViewById;
        if (data != null) {
            Intent intent = resultCode == -1 ? data : null;
            if (intent != null) {
                int intExtra = intent.getIntExtra("key_ticket_position", -1);
                if (intExtra != -1 && (viewPagerFindViewById = findViewById(R.id.ticket_list_view_pager)) != null && viewPagerFindViewById.getCurrentItem() != intExtra) {
                    supportPostponeEnterTransition();
                    viewPagerFindViewById.c(new j(intExtra, viewPagerFindViewById, this));
                    viewPagerFindViewById.M(intExtra, false);
                }
                X8.a.a.b(new ActivityReenterEvent(resultCode, data));
            }
        }
    }

    private final void n7() {
        AppearAnimationView appearAnimationViewE6 = e6();
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        appearAnimationViewE6.d(loginSession != null ? loginSession.f() : false, ((User) g3().getUserStore().b()).getUserInfo());
    }

    private final LoadingVideoFrameLayout o6() {
        return (LoadingVideoFrameLayout) this.video.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o7() throws UnsupportedEncodingException {
        v7.f fVar = v7.f.a;
        String strB = fVar.b();
        if (strB != null) {
            String strDecode = URLDecoder.decode(strB, C0462d.UTF_8.name());
            C1346t.e(strDecode, "decode(...)");
            Uri uri = Uri.parse(strDecode);
            C1277e c1277e = C1277e.a;
            UserInfoRealmObject userInfo = ((User) g3().getUserStore().b()).getUserInfo();
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink brazeDeepLinkE = c1277e.e(userInfo != null ? userInfo.en() : null, uri);
            startActivity(BrazeRoutingActivity.INSTANCE.a(this, brazeDeepLinkE));
            X2().P(brazeDeepLinkE.getMaTarget(), brazeDeepLinkE.getMaLabel());
        }
        fVar.t0((String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p6() throws UnsupportedEncodingException {
        s7();
        j7();
        h7();
        r7();
        q7();
        p7(getIntent());
        o7();
    }

    private final void p7(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("key_attraction_facility_code")) == null) {
            return;
        }
        p066w8.d.c(f6(), new ActionCreate[]{m6().B(stringExtra)}, null, null, 6, null);
    }

    private final void q6() {
        o6().setVisibility(8);
        e6().setVisibility(8);
        j6().setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q7() {
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        v7.f fVar = v7.f.a;
        if (fVar.d() == null || !zF) {
            if (fVar.d() != null) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1041));
            }
        } else {
            String strD = fVar.d();
            if (strD != null) {
                InterfaceC1272b0.a.d(this, this, y0.I, strD, null, ta.n.c.b, 8, null);
            }
            fVar.v0((String) null);
        }
    }

    private final void r7() {
        v7.f fVar = v7.f.a;
        String strE = fVar.e();
        if (strE != null) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().C(strE)}, null, null, 6, null);
        }
        fVar.w0((String) null);
    }

    private final void s6() {
        String strEn;
        o6().setDayNight(v7.f.a.a());
        n7();
        V7();
        if (Z1.NON.b()) {
            H7();
            if (S8.e.a.b() != S8.a.NORMAL) {
                q.g(h6(), new Ka.a[]{g6().n(new LatLng(0.0d, 0.0d))}, null, null, 6, null);
            }
        }
        UserInfoRealmObject userInfo = ((User) g3().getUserStore().b()).getUserInfo();
        if (userInfo == null || (strEn = userInfo.en()) == null) {
            return;
        }
        X2().x1(strEn);
    }

    private final void s7() {
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        v7.f fVar = v7.f.a;
        if (fVar.c() && !zF) {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(701));
        }
        fVar.u0(false);
    }

    private final boolean t6(int requestCode, Intent data) {
        return (requestCode == 1042 || requestCode == 1009 || requestCode == 1016 || requestCode == 1011 || requestCode == 1040) && h0.INSTANCE.a(data) == h0.MOBILE_ORDER_ADDED;
    }

    private final void t7() {
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        v7.f fVar = v7.f.a;
        if (fVar.f()) {
            if (zF) {
                X8.a.a.b(new ActivityResultEvent(1017, -1, null));
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1017));
            }
        }
        fVar.x0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void u7() {
        v7.f fVar = v7.f.a;
        if (fVar.g()) {
            startActivity(PhotoMapActivity.INSTANCE.a(this));
            fVar.y0(false);
        }
    }

    private final void v7() {
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        v7.f fVar = v7.f.a;
        if (fVar.h()) {
            if (zF) {
                z4();
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1047));
            }
        }
        fVar.z0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [jp.tokyodisneyresort.portalapp.ui.main.MainActivity] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.util.ArrayList, java.util.Collection] */
    private final void w6() {
        ?? K;
        ?? r2;
        final p032kotlin.jvm.internal.N n = new p032kotlin.jvm.internal.N();
        List list = (List) n6().i0().e();
        if (list != null) {
            K = new ArrayList();
            for (Object obj : list) {
                if (((IgnoredLoadingError) obj).getException() != null) {
                    K.add(obj);
                }
            }
        } else {
            K = C1321q.k();
        }
        n.a = K;
        if (((List) K).isEmpty()) {
            return;
        }
        Iterable iterable = (Iterable) n.a;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((IgnoredLoadingError) it.next()).getException() instanceof OlcOneIDException) {
                    D7();
                    Iterable iterable2 = (Iterable) n.a;
                    ?? arrayList = new ArrayList();
                    for (Object obj2 : iterable2) {
                        if (!(((IgnoredLoadingError) obj2).getException() instanceof OlcOneIDException)) {
                            arrayList.add(obj2);
                        }
                    }
                    n.a = arrayList;
                    break;
                }
            }
        }
        Throwable exception = ((IgnoredLoadingError) ((List) n.a).get(0)).getException();
        if (exception != null) {
            ?? r3 = this;
            K.s(r3, exception, new Ka.a() { // from class: o9.L
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.x6();
                }
            }, new Ka.a() { // from class: o9.M
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.y6(this.a, n);
                }
            }, L.SNACKBAR, null, false, 96, null);
            r2 = r3;
        } else {
            r2 = this;
        }
        p066w8.d.c(r2.f6(), new ActionCreate[]{r2.m6().q()}, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w7() {
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        v7.f fVar = v7.f.a;
        if (fVar.i()) {
            if (zF) {
                startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, this, y0.b, null, null, 12, null), 1049);
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1048));
            }
        }
        fVar.A0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x6() {
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x7() {
        if (C1346t.a(n6().k0().e(), Boolean.TRUE)) {
            A9.l lVarD3 = d3();
            String string = getString(R.string.label_latest_information_not_obtained_title);
            C1346t.e(string, "getString(...)");
            String string2 = getString(R.string.label_latest_information_not_obtained_message);
            C1346t.e(string2, "getString(...)");
            String string3 = getString(R.string.label_latest_information_not_obtained_action);
            C1346t.e(string3, "getString(...)");
            lVarD3.f(new A9.a.LatestInformationNotObtainedNotice(string, string2, string3, new Ka.a() { // from class: o9.N
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.y7(this.a);
                }
            }));
        }
        p066w8.d.c(f6(), new ActionCreate[]{m6().s()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y6(MainActivity mainActivity, p032kotlin.jvm.internal.N n) {
        p066w8.d dVarF6 = mainActivity.f6();
        ActionCreate[] actionCreateArr = (ActionCreate[]) mainActivity.l6((List) n.a).toArray(new ActionCreate[0]);
        p066w8.d.c(dVarF6, (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y7(MainActivity mainActivity) {
        Ka.a<G> aVar = new Ka.a() { // from class: o9.X
            @Override // Ka.a
            public final Object invoke() {
                return MainActivity.z7();
            }
        };
        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = mainActivity.c6();
        if (bVarC6 != null) {
            bVarC6.A3(p058ta.h.c, 4L, aVar);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z7() {
        X8.a.a.b(Y8.q.a);
        return G.a;
    }

    @Override // p029k9.m
    public Q4.d A0() {
        Q4.d dVar = this.fusedLocationClient;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("fusedLocationClient");
        return null;
    }

    public final void A6(Sb.a request) {
        C1346t.f(request, "request");
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.j.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.e.b)}, null, null, 6, null);
        }
        q.g(h6(), new Ka.a[]{g6().j()}, null, null, 6, null);
        d3().f(S5(this, A9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    public final void B6() {
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.m.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.j.b)}, null, null, 6, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void C0(q0 q0Var, Intent intent) {
        a.C0119a.i(this, q0Var, intent);
    }

    public final void C6(Sb.a request) {
        C1346t.f(request, "request");
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.m.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.j.b)}, null, null, 6, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.b.InterfaceC0120b
    public void F() {
        C1482i0.a(this);
    }

    public void F7(PremierAccessMasterV3 premierAccessMasterV3, Ka.a<G> aVar, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        C0.a.c(this, premierAccessMasterV3, aVar, fragmentManager, bVar);
    }

    /* JADX INFO: renamed from: H5, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<Object> f() {
        return d6();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void I(Context context, int i2, StandbyPassCategory standbyPassCategory, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar, Ka.a<G> aVar2) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.d(this, context, i2, standbyPassCategory, fragmentManager, bVar, aVar, aVar2);
    }

    public void I5(q0 q0Var, Intent intent) {
        a.C0119a.a(this, q0Var, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d.c
    public void J0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(categoryType, "categoryType");
        startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 1008);
    }

    public void J5(Intent intent) {
        a.C0119a.b(this, intent);
    }

    @Override // p029k9.m
    public void K(r rVar) {
        C1346t.f(rVar, "<set-?>");
        this.settingsClient = rVar;
    }

    public void K5(q0 q0Var, Intent intent) {
        a.C0119a.c(this, q0Var, intent);
    }

    @Override // p029k9.m
    public void L(Q4.d dVar) {
        C1346t.f(dVar, "<set-?>");
        this.fusedLocationClient = dVar;
    }

    public void L5(Intent intent) {
        a.C0119a.d(this, intent);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void M0(String str) {
        this.tpsDeepLinkQuery = str;
    }

    public void M5(Intent intent) {
        a.C0119a.e(this, intent);
    }

    @Override // p029k9.m
    public void N(LocationRequest locationRequest) {
        C1346t.f(locationRequest, "<set-?>");
        this.locationRequest = locationRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // M8.b.InterfaceC0030b
    public void O(M8.d serviceType, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(serviceType, "serviceType");
        C1346t.f(categoryType, "categoryType");
        int i2 = c.b[serviceType.ordinal()];
        if (i2 == 1) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().M(categoryType)}, null, null, 6, null);
        } else if (i2 == 2) {
            startActivityForResult(EntryRequestActivity.Companion.b(EntryRequestActivity.INSTANCE, this, categoryType, null, 4, null), 1008);
        } else {
            if (i2 != 3) {
                return;
            }
            p066w8.d.c(f6(), new ActionCreate[]{m6().E(categoryType)}, null, null, 6, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public LoadingVideoFrameLayout.b O0() {
        return o6().getState();
    }

    public void O5(Intent intent) {
        a.C0119a.f(this, intent);
    }

    @Override // p029k9.m
    public Q4.m R0() {
        Q4.m mVar = this.locationSettingsRequest;
        if (mVar != null) {
            return mVar;
        }
        C1346t.w("locationSettingsRequest");
        return null;
    }

    public A9.a.GpsNotice S5(androidx.appcompat.app.c cVar, A9.a.u uVar) {
        return m.a.g(this, cVar, uVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void U(Context context, int i2, StandbyPassMaster standbyPassMaster, FragmentManager fragmentManager, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.g(this, context, i2, standbyPassMaster, fragmentManager, bVar, aVar);
    }

    @SuppressLint({"MissingPermission"})
    public void U7(androidx.appcompat.app.c cVar) {
        m.a.l(this, cVar);
    }

    @Override // I8.q0
    public View V2() {
        M m = this.binding;
        if (m == null) {
            C1346t.w("binding");
            m = null;
        }
        return m.A;
    }

    @Override // I8.q0
    public u<Q7.b> W2() {
        return this.deepLinkStartServiceResultObserver;
    }

    public final void W5() {
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.j.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.e.b)}, null, null, 6, null);
        }
        C1277e.a.h();
        U7(this);
    }

    public final void X5() {
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.m.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.j.b)}, null, null, 6, null);
        }
    }

    public void Y5(q0 q0Var, Intent intent) {
        a.C0119a.h(this, q0Var, intent);
    }

    @Override // I8.q0
    /* JADX INFO: renamed from: Z2, reason: from getter */
    public boolean getNeedFetchWhenMobileOrderCancel() {
        return this.needFetchWhenMobileOrderCancel;
    }

    @Override // p029k9.m
    public LocationRequest d0() {
        LocationRequest locationRequest = this.locationRequest;
        if (locationRequest != null) {
            return locationRequest;
        }
        C1346t.w("locationRequest");
        return null;
    }

    public final DispatchingAndroidInjector<Object> d6() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public void d8() {
        m.a.p(this);
    }

    @Override // p029k9.m
    public void e0(m.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.locationCallBack = bVar;
    }

    public final p066w8.d f6() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1830s1 g6() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    @Override // p029k9.m
    public void h0(Q4.m mVar) {
        C1346t.f(mVar, "<set-?>");
        this.locationSettingsRequest = mVar;
    }

    public final q<LocationState> h6() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    @Override // p029k9.m
    public r m() {
        r rVar = this.settingsClient;
        if (rVar != null) {
            return rVar;
        }
        C1346t.w("settingsClient");
        return null;
    }

    public final G1 m6() {
        G1 g1 = this.sharedActionCreator;
        if (g1 != null) {
            return g1;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    @Override // p029k9.m
    public m.b n0() {
        m.b bVar = this.locationCallBack;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("locationCallBack");
        return null;
    }

    public final MainScreenStore n6() {
        MainScreenStore mainScreenStore = this.sharedStore;
        if (mainScreenStore != null) {
            return mainScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityReenter(int resultCode, Intent data) {
        super/*android.app.Activity*/.onActivityReenter(resultCode, data);
        m7(resultCode, data);
        this.isActivityReenter = true;
    }

    @Override // I8.q0
    protected void onActivityResult(final int requestCode, final int resultCode, final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        v7.f fVar = v7.f.a;
        fVar.k1(N5(requestCode, resultCode, data));
        Q5(resultCode);
        if (requestCode == 1) {
            if (resultCode == -1) {
                U7(this);
                return;
            } else {
                if (resultCode != 0) {
                    return;
                }
                d8();
                q.g(h6(), new Ka.a[]{g6().j()}, null, null, 6, null);
                d3().f(S5(this, A9.a.u.LOCATION_SETTINGS));
                return;
            }
        }
        if (requestCode == 701) {
            if (resultCode == -1 && C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.l.b)) {
                p066w8.d.c(f6(), new ActionCreate[]{m6().P(new jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded(jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE_WITH_LOGIN))}, null, null, 6, null);
                return;
            }
            return;
        }
        if (requestCode == 1000) {
            X8.a aVar = X8.a.a;
            aVar.b(new ActivityResultEvent(1045, resultCode, data));
            if (fVar.f0()) {
                aVar.b(new ActivityResultEvent(requestCode, resultCode, data));
            } else if (!this.isActivityReenter) {
                m7(resultCode, data);
            }
            this.isActivityReenter = false;
            return;
        }
        if (requestCode != 1009) {
            if (requestCode != 1014) {
                if (requestCode == 1016) {
                    if (resultCode == -1) {
                        Serializable serializableExtra = data != null ? data.getSerializableExtra("key_spotlight") : null;
                        final SpotLightDetailActivity.SpotlightSerializable bVar = serializableExtra instanceof SpotLightDetailActivity.SpotlightSerializable ? (SpotLightDetailActivity.SpotlightSerializable) serializableExtra : null;
                        Serializable serializableExtra2 = data != null ? data.getSerializableExtra("key_web_view_mobile_oder") : null;
                        final y0 y0Var = serializableExtra2 instanceof y0 ? (y0) serializableExtra2 : null;
                        if ((bVar != null ? bVar.getSpotlightButtonAction() : null) == A0.e) {
                            Tb.c<R> cVarF = Tb.c.y(300L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
                            final l lVar = new l() { // from class: o9.Z
                                @Override // Ka.l
                                public final Object invoke(Object obj) {
                                    return MainActivity.E6(this.a, bVar, (Long) obj);
                                }
                            };
                            cVarF.v(new Xb.b() { // from class: o9.a0
                                @Override // Xb.b
                                public final void a(Object obj) {
                                    MainActivity.F6(lVar, obj);
                                }
                            });
                            return;
                        } else if (y0Var == null) {
                            X8.a.a.b(new ActivityResultEvent(requestCode, resultCode, data));
                            G g2 = G.a;
                            return;
                        } else {
                            Tb.c<R> cVarF2 = Tb.c.y(300L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
                            final l lVar2 = new l() { // from class: o9.b0
                                @Override // Ka.l
                                public final Object invoke(Object obj) {
                                    return MainActivity.G6(this.a, y0Var, (Long) obj);
                                }
                            };
                            cVarF2.v(new Xb.b() { // from class: o9.c0
                                @Override // Xb.b
                                public final void a(Object obj) {
                                    MainActivity.H6(lVar2, obj);
                                }
                            });
                            return;
                        }
                    }
                    return;
                }
                if (requestCode != 1023) {
                    if (requestCode != 1033) {
                        if (requestCode == 1037) {
                            return;
                        }
                        if (requestCode == 1041) {
                            if (resultCode != -1) {
                                fVar.v0((String) null);
                                return;
                            }
                            return;
                        }
                        if (requestCode == 1020) {
                            return;
                        }
                        if (requestCode == 1021) {
                            if (resultCode != -1) {
                                fVar.G0((String) null);
                                return;
                            }
                            return;
                        }
                        if (requestCode != 1028 && requestCode != 1029) {
                            switch (requestCode) {
                                case 1005:
                                case 1006:
                                    break;
                                case 1007:
                                    if (resultCode != -1) {
                                        fVar.f1((String) null);
                                    }
                                    break;
                                default:
                                    if (t6(requestCode, data)) {
                                        b8.h hVarW = fVar.w();
                                        b8.h hVar = b8.h.b;
                                        if (hVarW != hVar) {
                                            fVar.P0(hVar);
                                            fVar.N0(data != null ? data.getStringExtra("key_mobile_order_id") : null);
                                        }
                                        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = c6();
                                        if (bVarC6 != null) {
                                            jp.tokyodisneyresort.portalapp.ui.main.b.B3(bVarC6, p058ta.h.c, 4L, null, 4, null);
                                        }
                                    } else if (requestCode != 1040) {
                                        X8.a.a.b(new ActivityResultEvent(requestCode, resultCode, data));
                                    } else {
                                        h0 h0VarA = h0.INSTANCE.a(data);
                                        if ((h0VarA == h0.MOBILE_ORDER_CHANGED || h0VarA == h0.MOBILE_ORDER_CANCELED) && fVar.w() != b8.h.a) {
                                            fVar.P0(b8.h.b);
                                        }
                                    }
                                    break;
                            }
                            return;
                        }
                    }
                    Tb.c<R> cVarF3 = Tb.c.y(500L, TimeUnit.MILLISECONDS).f(new jp.tokyodisneyresort.portalapp.utils.C0());
                    final l lVar3 = new l() { // from class: o9.c
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return MainActivity.I6(requestCode, resultCode, data, (Long) obj);
                        }
                    };
                    cVarF3.v(new Xb.b() { // from class: o9.d
                        @Override // Xb.b
                        public final void a(Object obj) {
                            MainActivity.J6(lVar3, obj);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode == -1) {
            Ka.a<G> aVar2 = new Ka.a() { // from class: o9.Y
                @Override // Ka.a
                public final Object invoke() {
                    return MainActivity.D6(requestCode, resultCode, data);
                }
            };
            jp.tokyodisneyresort.portalapp.ui.main.b bVarC7 = c6();
            if (bVarC7 != null) {
                bVarC7.A3(p058ta.h.c, 4L, aVar2);
            }
        }
        if (requestCode == 1009 && h0.INSTANCE.a(data) == h0.MOBILE_ORDER_ADDED) {
            b8.h hVarW2 = fVar.w();
            b8.h hVar2 = b8.h.b;
            if (hVarW2 != hVar2) {
                fVar.P0(hVar2);
                fVar.N0(data != null ? data.getStringExtra("key_mobile_order_id") : null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        if (C1279f.a()) {
            DeployGate.T(this.deployGateCallback, true);
        }
        this.binding = androidx.databinding.f.g(this, R.layout.activity_main);
        v7.f.a.i1(0L);
        r6(this);
        X2().K0(getIntent());
        Y5(this, getIntent());
        this.requiredApiCachesCheckSubscription = e8();
        getOnBackPressedDispatcher().i(this, new g());
        C1960z0.z(C1960z0.y(n6().q0()), this, new l() { // from class: o9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.b7(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(n6().m0(), this, new l() { // from class: o9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.d7(this.a, (SmartKeyRealmObject) obj);
            }
        });
        C1960z0.B(n6().h0(), this, new l() { // from class: o9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.e7((String) obj);
            }
        });
        C1960z0.z(n6().l0(), this, new l() { // from class: o9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.K6(this.a, (o0) obj);
            }
        });
        C1960z0.B(n6().n0(), this, new l() { // from class: o9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.L6(this.a, (SpotlightResponse) obj);
            }
        });
        C1960z0.z(n6().j0(), this, new l() { // from class: o9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.O6(this.a, (p079za.q) obj);
            }
        });
        C1960z0.z(n6().a(), this, new l() { // from class: o9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.Q6(this.a, (B8.b) obj);
            }
        });
        C1960z0.z(n6().i0(), this, new l() { // from class: o9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.T6((List) obj);
            }
        });
        C1960z0.z(n6().o0(), this, new l() { // from class: o9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.U6(this.a, (p079za.q) obj);
            }
        });
        C1960z0.z(n6().f0(), this, new l() { // from class: o9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.W6(this.a, (Restaurant) obj);
            }
        });
        C1960z0.z(n6().e0(), this, new l() { // from class: o9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.X6(this.a, (AttractionV2) obj);
            }
        });
        C1960z0.z(n6().p0(), this, new l() { // from class: o9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.Y6(this.a, (a) obj);
            }
        });
        C1960z0.j(n6().c0(), n6().k0()).i(this, new h(new l() { // from class: o9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.Z6(this.a, (p079za.q) obj);
            }
        }));
        this.needsInitialize = true;
        p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.m.b)}, null, null, 6, null);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.fragmentHandler.d(null);
        h8();
        if (C1279f.a()) {
            DeployGate.X(this.deployGateCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        C1346t.f(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        setIntent(intent);
        int intExtra = intent.getIntExtra("key_fastpass_request_code", -1);
        if (intExtra != -1) {
            X8.a.a.b(new ActivityResultEvent(intExtra, -1, intent));
            intent.removeExtra("key_fastpass_request_code");
        }
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        this.fragmentHandler.a();
        if (o6().getVisibility() == 0) {
            o6().p();
        }
    }

    @SuppressLint({"NeedOnRequestPermissionsResult"})
    public void onRequestPermissionsResult(int requestCode, String[] permissions2, int[] grantResults) {
        C1346t.f(permissions2, "permissions");
        C1346t.f(grantResults, "grantResults");
        super/*androidx.fragment.app.u*/.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        C1482i0.c(this, requestCode, grantResults);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestart() {
        super/*android.app.Activity*/.onRestart();
        s7();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        this.fragmentHandler.d(this);
        this.fragmentHandler.c();
        if (o6().getVisibility() == 0) {
            o6().t();
        }
        if (o6().getVisibility() == 8) {
            j7();
            h7();
            s7();
            q7();
            t7();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        if (C1936n.l(this, "android.permission.ACCESS_FINE_LOCATION")) {
            U7(this);
        } else if (!this.needsInitialize && C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.a.b)) {
            C1482i0.a(this);
        }
        if (o6().getState().b(LoadingVideoFrameLayout.b.FINISH_LOADING)) {
            y4();
        }
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = Y2().getStore().e.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final l lVar = new l() { // from class: o9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MainActivity.f7(this.a, (N) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: o9.m
            @Override // Xb.b
            public final void a(Object obj) {
                MainActivity.g7(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        jp.tokyodisneyresort.portalapp.ui.main.b bVarC6 = c6();
        if (bVarC6 != null && C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.a.b) && bVarC6.N1()) {
            w7.d.a.k(this, w7.b.c);
        }
    }

    protected void onStop() {
        super.onStop();
        d8();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
        A4();
        v7.f.a.D1(false);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void p(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, FragmentManager fragmentManager, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.c(this, context, i2, entryRequestMasterV2, z, fragmentManager, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    public void q0(boolean z) {
        this.isTpsShown = z;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.main.a
    /* JADX INFO: renamed from: r0, reason: from getter */
    public String getTpsDeepLinkQuery() {
        return this.tpsDeepLinkQuery;
    }

    public void r6(androidx.appcompat.app.c cVar) {
        m.a.k(this, cVar);
    }

    /* JADX INFO: renamed from: u6, reason: from getter */
    public final boolean getIsParkSelectionReady() {
        return this.isParkSelectionReady;
    }

    /* JADX INFO: renamed from: v6, reason: from getter */
    public boolean getIsTpsShown() {
        return this.isTpsShown;
    }

    @Override // p029k9.m
    public Q4.k w() {
        return new d();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.entryrequest.d
    public void w0(Context context, int i2, EntryRequestMasterV2 entryRequestMasterV2, boolean z, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.entryrequest.d.b.a(this, context, i2, entryRequestMasterV2, z, aVar);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c
    public void z(Context context, int i2, StandbyPassCategory standbyPassCategory, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, P7.a aVar) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.c.b.b(this, context, i2, standbyPassCategory, bVar, aVar);
    }

    public final void z6() {
        if (C1346t.a(n6().q0().e(), jp.tokyodisneyresort.portalapp.ui.main.c.j.b)) {
            p066w8.d.c(f6(), new ActionCreate[]{m6().P(jp.tokyodisneyresort.portalapp.ui.main.c.e.b)}, null, null, 6, null);
        }
        q.g(h6(), new Ka.a[]{g6().j()}, null, null, 6, null);
        d3().f(S5(this, A9.a.u.APPLICATION_DETAILS_SETTINGS));
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/MainActivity$j", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j implements ViewPager.j {
        final /* synthetic */ int a;
        final /* synthetic */ ViewPager b;
        final /* synthetic */ MainActivity c;

        public j(int i, ViewPager viewPager, MainActivity mainActivity) {
            this.a = i;
            this.b = viewPager;
            this.c = mainActivity;
        }

        public void f(int position) {
            if (position == this.a) {
                this.b.I(this);
                jp.tokyodisneyresort.portalapp.utils.O.d("MainActivity", this.c.new i());
            }
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/MainActivity$e", "Lcom/deploygate/sdk/f;", "", "revision", "", "versionName", "versionCode", "Lza/G;", "a", "(ILjava/lang/String;I)V", "", "isServiceAvailable", "c", "(Z)V", "isManaged", "isAuthorized", "loginUsername", "isStopped", "b", "(ZZLjava/lang/String;Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements com.deploygate.sdk.f {
        e() {
        }

        public void b(boolean isManaged, boolean isAuthorized, String loginUsername, boolean isStopped) {
            if (isAuthorized) {
                return;
            }
            Toast.makeText((Context) MainActivity.this, (CharSequence) "This device is not authorized to use this app", 0).show();
            MainActivity.this.finish();
        }

        public void c(boolean isServiceAvailable) {
            if (isServiceAvailable) {
                return;
            }
            Toast.makeText((Context) MainActivity.this, (CharSequence) "DeployGate is not available", 0).show();
            MainActivity.this.finish();
        }

        public void a(int revision, String versionName, int versionCode) {
        }
    }
}
