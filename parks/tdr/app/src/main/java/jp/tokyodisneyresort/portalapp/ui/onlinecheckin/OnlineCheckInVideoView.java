package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import K0.A;
import K0.u;
import Ka.a;
import O7.f;
import O7.v;
import U7.C1948t;
import U7.P0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import java.io.File;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p079za.G;
import x7.n3;

/* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u001d\u0010\u001eJW\u0010$\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0014¢\u0006\u0004\b&\u0010\u001aJI\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u001aJ7\u00102\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b2\u00103J+\u00104\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u00105J+\u00106\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b6\u00107J3\u00108\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b8\u00109J#\u0010:\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b:\u0010;J#\u0010<\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b<\u0010;J#\u0010=\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b=\u0010;R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00106R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInVideoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "Lza/G;", "setSmartKey", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "d0", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "Lta/c;", "onlineCheckInStep", "", "isLooping", "Lkotlin/Function0;", "completionCallback", "p0", "(Lta/c;ZLKa/a;)V", "u0", "()V", "", "operationMessage", "h0", "(Lta/c;Ljava/lang/String;ZLKa/a;)V", "LO7/v;", "hotelCode", "LO7/f;", "buildingCode", "isVip", "g0", "(Lta/c;LO7/v;LO7/f;ZLjava/lang/String;ZLKa/a;)V", "onDetachedFromWindow", "Landroid/net/Uri;", "uri", "onFirstFrame", "onError", "onCompletion", "y0", "(Landroid/net/Uri;ZLKa/a;LKa/a;LKa/a;)V", "Landroidx/media3/exoplayer/ExoPlayer;", "c0", "()Landroidx/media3/exoplayer/ExoPlayer;", "b0", "e0", "(LO7/v;LO7/f;ZLjava/lang/String;)V", "V", "(LO7/v;LO7/f;Z)I", "Z", "(Lta/c;LO7/v;LO7/f;)Ljava/lang/String;", "a0", "(Lta/c;ZLO7/v;LO7/f;)Ljava/lang/String;", "T", "(LO7/v;LO7/f;)Ljava/lang/String;", "R", "X", "Lx7/n3;", "y", "Lx7/n3;", "binding", "z", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/ui/PlayerView;", "A", "Landroidx/media3/ui/PlayerView;", "playerView", "LK0/A$d;", "B", "LK0/A$d;", "currentListener", "C", "isVideoPlayError", "D", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "E", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInVideoView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isVideoPlayError;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private SmartKeyRealmObject smartKey;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final n3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[v.values().length];
            try {
                iArr2[v.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[v.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[v.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[v.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[v.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[v.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[p058ta.c.values().length];
            try {
                iArr3[p058ta.c.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[p058ta.c.AFTER_CHECK_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[p058ta.c.KEY_PREPARATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[p058ta.c.KEY_BEFORE_DOWNLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[p058ta.c.ATTENTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[p058ta.c.KEY_COMPLETED_DOWNLOAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[p058ta.c.KEY_DONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[p058ta.c.UNLOCK_START.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[p058ta.c.SEARCH_LOCK.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[p058ta.c.SEARCHED_LOCK.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[p058ta.c.UNLOCKING.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[p058ta.c.UNLOCKING_SUCCESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[p058ta.c.UNLOCKING_ERROR_NO_SEARCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[p058ta.c.UNLOCKING_ERROR_SEARCHED.ordinal()] = 14;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[p058ta.c.UNLOCKING_CANCEL.ordinal()] = 15;
            } catch (NoSuchFieldError unused23) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInVideoView$c", "LK0/A$d;", "Lza/G;", "Y", "()V", "", "playbackState", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements A.d {
        final /* synthetic */ a<G> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ a<G> c;
        final /* synthetic */ a<G> d;

        c(a<G> aVar, boolean z, a<G> aVar2, a<G> aVar3) {
            this.a = aVar;
            this.b = z;
            this.c = aVar2;
            this.d = aVar3;
        }

        public void S(int playbackState) {
            if (this.b || playbackState != 4) {
                return;
            }
            this.c.invoke();
        }

        public void Y() {
            this.a.invoke();
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            this.d.invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String R(v hotelCode, f buildingCode) {
        switch (hotelCode == null ? -1 : b.b[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                int i = R.raw.oc_check_in_dah;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                return P0.d(i, context);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                int i2 = R.raw.oc_check_in_dhm;
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                return P0.d(i2, context2);
            case 3:
                int i3 = R.raw.oc_check_in_tdh;
                Context context3 = getContext();
                C1346t.e(context3, "getContext(...)");
                return P0.d(i3, context3);
            case 4:
                int i4 = R.raw.oc_check_in_tsh;
                Context context4 = getContext();
                C1346t.e(context4, "getContext(...)");
                return P0.d(i4, context4);
            case 5:
                return S(buildingCode, this);
            case 6:
                int i5 = R.raw.oc_check_in_fsh;
                Context context5 = getContext();
                C1346t.e(context5, "getContext(...)");
                return P0.d(i5, context5);
            default:
                return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final String S(f fVar, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i = fVar == null ? -1 : b.a[fVar.ordinal()];
        if (i == -1 || i == 1) {
            int i2 = R.raw.oc_check_in_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C1346t.e(context, "getContext(...)");
            return P0.d(i2, context);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = R.raw.oc_check_in_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C1346t.e(context2, "getContext(...)");
        return P0.d(i3, context2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String T(v hotelCode, f buildingCode) {
        switch (hotelCode == null ? -1 : b.b[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                int i = R.raw.oc_check_in_tutorial_dah;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                return P0.d(i, context);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                int i2 = R.raw.oc_check_in_tutorial_dhm;
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                return P0.d(i2, context2);
            case 3:
                int i3 = R.raw.oc_check_in_tutorial_tdh;
                Context context3 = getContext();
                C1346t.e(context3, "getContext(...)");
                return P0.d(i3, context3);
            case 4:
                int i4 = R.raw.oc_check_in_tutorial_tsh;
                Context context4 = getContext();
                C1346t.e(context4, "getContext(...)");
                return P0.d(i4, context4);
            case 5:
                return U(buildingCode, this);
            case 6:
                int i5 = R.raw.oc_check_in_tutorial_fsh;
                Context context5 = getContext();
                C1346t.e(context5, "getContext(...)");
                return P0.d(i5, context5);
            default:
                return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final String U(f fVar, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i = fVar == null ? -1 : b.a[fVar.ordinal()];
        if (i == -1 || i == 1) {
            int i2 = R.raw.oc_check_in_tutorial_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C1346t.e(context, "getContext(...)");
            return P0.d(i2, context);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = R.raw.oc_check_in_tutorial_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C1346t.e(context2, "getContext(...)");
        return P0.d(i3, context2);
    }

    private final int V(v hotelCode, f buildingCode, boolean isVip) {
        switch (hotelCode == null ? -1 : b.b[hotelCode.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return isVip ? R.drawable.oc_magic_stand_by_vip_still_dah : R.drawable.oc_magic_stand_by_still_dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return isVip ? R.drawable.oc_magic_stand_by_vip_still_dhm : R.drawable.oc_magic_stand_by_still_dhm;
            case 3:
                return isVip ? R.drawable.oc_magic_stand_by_vip_still_tdh : R.drawable.oc_magic_stand_by_still_tdh;
            case 4:
                return R.drawable.oc_magic_stand_by_still_tsh;
            case 5:
                return W(buildingCode);
            case 6:
                return isVip ? R.drawable.oc_magic_stand_by_vip_still_fsh : R.drawable.oc_magic_stand_by_still_fsh;
        }
    }

    private static final int W(f fVar) {
        int i = fVar == null ? -1 : b.a[fVar.ordinal()];
        if (i == -1 || i == 1) {
            return R.drawable.oc_magic_stand_by_still_dch_disover;
        }
        if (i == 2) {
            return R.drawable.oc_magic_stand_by_still_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String X(v hotelCode, f buildingCode) {
        switch (hotelCode == null ? -1 : b.b[hotelCode.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                int i = R.raw.oc_stand_by_dah;
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                return P0.d(i, context);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                int i2 = R.raw.oc_stand_by_dhm;
                Context context2 = getContext();
                C1346t.e(context2, "getContext(...)");
                return P0.d(i2, context2);
            case 3:
                int i3 = R.raw.oc_stand_by_tdh;
                Context context3 = getContext();
                C1346t.e(context3, "getContext(...)");
                return P0.d(i3, context3);
            case 4:
                int i4 = R.raw.oc_stand_by_tsh;
                Context context4 = getContext();
                C1346t.e(context4, "getContext(...)");
                return P0.d(i4, context4);
            case 5:
                return Y(buildingCode, this);
            case 6:
                int i5 = R.raw.oc_stand_by_fsh;
                Context context5 = getContext();
                C1346t.e(context5, "getContext(...)");
                return P0.d(i5, context5);
            default:
                return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final String Y(f fVar, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i = fVar == null ? -1 : b.a[fVar.ordinal()];
        if (i == -1 || i == 1) {
            int i2 = R.raw.oc_stand_by_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C1346t.e(context, "getContext(...)");
            return P0.d(i2, context);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = R.raw.oc_stand_by_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C1346t.e(context2, "getContext(...)");
        return P0.d(i3, context2);
    }

    private final String Z(p058ta.c onlineCheckInStep, v hotelCode, f buildingCode) {
        int i = b.c[onlineCheckInStep.ordinal()];
        if (i == 1) {
            return T(hotelCode, buildingCode);
        }
        if (i == 2) {
            return R(hotelCode, buildingCode);
        }
        if (i == 3 || i == 4 || i == 5) {
            return X(hotelCode, buildingCode);
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String a0(p058ta.c onlineCheckInStep, boolean isVip, v hotelCode, f buildingCode) {
        String str;
        String strB = null;
        if (hotelCode == v.f) {
            if (buildingCode != null) {
                strB = buildingCode.b();
            }
        } else if (hotelCode != null) {
            strB = hotelCode.b();
        }
        if (strB == null) {
            return "";
        }
        switch (b.c[onlineCheckInStep.ordinal()]) {
            case 6:
                str = "oc_magic";
                break;
            case 7:
                str = "oc_magic_stand_by";
                break;
            case 8:
                str = "oc_unlock_tap";
                break;
            case 9:
                str = "oc_unlock_stand_by_a";
                break;
            case 10:
                str = "oc_unlock_stand_by_b_start";
                break;
            case 11:
                str = "oc_unlock_stand_by_b";
                break;
            case 12:
                str = "oc_unlock_success";
                break;
            case 13:
                str = "oc_unlock_error_a";
                break;
            case 14:
                str = "oc_unlock_error_b";
                break;
            case 15:
                str = "oc_unlock_stand_by_cancel";
                break;
            default:
                return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getFilesDir() + "/");
        sb2.append(str);
        if (isVip) {
            sb2.append("_vip");
        }
        sb2.append("_" + strB + ".mp4");
        return sb2.toString();
    }

    private final void b0() {
        ExoPlayer exoPlayer;
        A.d dVar = this.currentListener;
        if (dVar != null && (exoPlayer = this.player) != null) {
            exoPlayer.l0(dVar);
        }
        this.currentListener = null;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.a();
        }
        this.player = null;
        this.playerView.setPlayer((A) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ExoPlayer c0() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer;
        }
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C1948t.a(context);
        this.player = exoPlayerA;
        this.playerView.setPlayer(exoPlayerA);
        return exoPlayerA;
    }

    private final void e0(v hotelCode, f buildingCode, boolean isVip, String operationMessage) {
        View viewLoading = this.binding.B;
        C1346t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        this.binding.x.setImageResource(V(hotelCode, buildingCode, isVip));
        ImageView image = this.binding.x;
        C1346t.e(image, "image");
        if (image.getVisibility() == 8) {
            ImageView image2 = this.binding.x;
            C1346t.e(image2, "image");
            q1.H(image2, R.animator.fade_in, 0, 0, null, new a() { // from class: C9.v
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.f0(this.a);
                }
            }, 12, null);
        }
        TextView messageOperation = this.binding.y;
        C1346t.e(messageOperation, "messageOperation");
        d1.j(messageOperation, operationMessage);
        if (operationMessage != null) {
            TextView messageOperation2 = this.binding.y;
            C1346t.e(messageOperation2, "messageOperation");
            if (messageOperation2.getVisibility() == 8) {
                TextView messageOperation3 = this.binding.y;
                C1346t.e(messageOperation3, "messageOperation");
                q1.H(messageOperation3, R.animator.fade_in, 0, 0, null, null, 28, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(OnlineCheckInVideoView onlineCheckInVideoView) {
        onlineCheckInVideoView.playerView.setVisibility(8);
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i0(OnlineCheckInVideoView onlineCheckInVideoView, p058ta.c cVar, v vVar, f fVar, boolean z, String str, boolean z2, a aVar, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            z2 = false;
        }
        onlineCheckInVideoView.g0(cVar, vVar, fVar, z, str2, z2, (i & 64) != 0 ? new a() { // from class: C9.C
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.n0();
            }
        } : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j0(OnlineCheckInVideoView onlineCheckInVideoView, p058ta.c cVar, String str, boolean z, a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            aVar = new a() { // from class: C9.B
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.m0();
                }
            };
        }
        onlineCheckInVideoView.h0(cVar, str, z, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k0(OnlineCheckInVideoView onlineCheckInVideoView, v vVar, f fVar, boolean z, String str, a aVar) {
        onlineCheckInVideoView.isVideoPlayError = true;
        onlineCheckInVideoView.e0(vVar, fVar, z, str);
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.B;
        C1346t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q0(OnlineCheckInVideoView onlineCheckInVideoView, p058ta.c cVar, boolean z, a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            aVar = new a() { // from class: C9.y
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.r0();
                }
            };
        }
        onlineCheckInVideoView.p0(cVar, z, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.B;
        C1346t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(OnlineCheckInVideoView onlineCheckInVideoView, a aVar) {
        onlineCheckInVideoView.isVideoPlayError = true;
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.B;
        C1346t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0() {
        return G.a;
    }

    private final void y0(Uri uri, boolean isLooping, a<G> onFirstFrame, a<G> onError, a<G> onCompletion) {
        ExoPlayer exoPlayerC0 = c0();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerC0.l0(dVar);
        }
        c cVar = new c(onFirstFrame, isLooping, onCompletion, onError);
        this.currentListener = cVar;
        exoPlayerC0.a0(cVar);
        exoPlayerC0.T(isLooping ? 1 : 0);
        exoPlayerC0.I0(u.b(uri));
        exoPlayerC0.t();
        exoPlayerC0.y();
    }

    public final SmartKeyRealmObject d0() {
        SmartKeyRealmObject smartKeyRealmObject = this.smartKey;
        if (smartKeyRealmObject == null) {
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(OnlineCheckInVideoView.class).getSimpleName() + " - SmartKeyRealmObject is Null"));
        }
        return smartKeyRealmObject;
    }

    public final void g0(p058ta.c onlineCheckInStep, final v hotelCode, final f buildingCode, final boolean isVip, final String operationMessage, boolean isLooping, final a<G> completionCallback) {
        C1346t.f(onlineCheckInStep, "onlineCheckInStep");
        C1346t.f(completionCallback, "completionCallback");
        if (!v7.f.a.l0(hotelCode, buildingCode, isVip) || this.isVideoPlayError) {
            e0(hotelCode, buildingCode, isVip, operationMessage);
            completionCallback.invoke();
            return;
        }
        TextView unlockMessageText = this.binding.A;
        C1346t.e(unlockMessageText, "unlockMessageText");
        unlockMessageText.setVisibility(onlineCheckInStep == p058ta.c.UNLOCK_START || onlineCheckInStep == p058ta.c.SEARCH_LOCK ? 0 : 8);
        Uri uriFromFile = Uri.fromFile(new File(a0(onlineCheckInStep, isVip, hotelCode, buildingCode)));
        C1346t.e(uriFromFile, "fromFile(...)");
        y0(uriFromFile, isLooping, new a() { // from class: C9.D
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.o0(this.a);
            }
        }, new a() { // from class: C9.E
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.k0(this.a, hotelCode, buildingCode, isVip, operationMessage, completionCallback);
            }
        }, completionCallback);
    }

    public final void h0(p058ta.c onlineCheckInStep, String operationMessage, boolean isLooping, a<G> completionCallback) {
        C1346t.f(onlineCheckInStep, "onlineCheckInStep");
        C1346t.f(completionCallback, "completionCallback");
        SmartKeyRealmObject smartKeyRealmObjectD0 = d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        g0(onlineCheckInStep, smartKeyRealmObjectD0.hn(), smartKeyRealmObjectD0.an(), smartKeyRealmObjectD0.vn(), operationMessage, isLooping, completionCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        b0();
    }

    public final void p0(p058ta.c onlineCheckInStep, boolean isLooping, final a<G> completionCallback) {
        C1346t.f(onlineCheckInStep, "onlineCheckInStep");
        C1346t.f(completionCallback, "completionCallback");
        SmartKeyRealmObject smartKeyRealmObjectD0 = d0();
        if (smartKeyRealmObjectD0 == null) {
            return;
        }
        Uri uri = Uri.parse(Z(onlineCheckInStep, smartKeyRealmObjectD0.hn(), smartKeyRealmObjectD0.an()));
        C1346t.e(uri, "parse(...)");
        y0(uri, isLooping, new a() { // from class: C9.z
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.s0(this.a);
            }
        }, new a() { // from class: C9.A
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.t0(this.a, completionCallback);
            }
        }, completionCallback);
    }

    public final void setSmartKey(SmartKeyRealmObject smartKey) {
        C1346t.f(smartKey, "smartKey");
        this.smartKey = smartKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0() {
        int i = R.raw.oc_unlock_tutorial;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        Uri uri = Uri.parse(P0.d(i, context));
        C1346t.e(uri, "parse(...)");
        y0(uri, true, new a() { // from class: C9.u
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.v0(this.a);
            }
        }, new a() { // from class: C9.w
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.w0();
            }
        }, new a() { // from class: C9.x
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.x0();
            }
        });
    }

    public /* synthetic */ OnlineCheckInVideoView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        n3 n3VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_smart_check_in_video, this, true);
        this.binding = n3VarE;
        this.playerView = n3VarE.z;
    }
}
