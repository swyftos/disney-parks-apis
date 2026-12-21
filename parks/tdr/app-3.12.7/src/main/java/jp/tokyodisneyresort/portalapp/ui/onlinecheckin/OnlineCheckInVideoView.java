package jp.tokyodisneyresort.portalapp.ui.onlinecheckin;

import J0.A;
import J0.u;
import Ka.a;
import L7.EnumC1439f;
import L7.EnumC1461v;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.File;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$raw;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p230r7.g;
import p256t7.AbstractC4998l3;
import p311xa.C5746u;
import p311xa.R0;
import p311xa.f1;
import p311xa.s1;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u001d\u0010\u001eJW\u0010$\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0014¢\u0006\u0004\b&\u0010\u001aJI\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u001aJ7\u00102\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b2\u00103J+\u00104\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u00105J+\u00106\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b6\u00107J3\u00108\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b8\u00109J#\u0010:\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b:\u0010;J#\u0010<\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b<\u0010;J#\u0010=\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b=\u0010;R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010=R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInVideoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "Lza/G;", "setSmartKey", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "f0", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "Lsa/c;", "onlineCheckInStep", "", "isLooping", "Lkotlin/Function0;", "completionCallback", "q0", "(Lsa/c;ZLKa/a;)V", "v0", "()V", "", "operationMessage", "j0", "(Lsa/c;Ljava/lang/String;ZLKa/a;)V", "LL7/v;", "hotelCode", "LL7/f;", "buildingCode", "isVip", "i0", "(Lsa/c;LL7/v;LL7/f;ZLjava/lang/String;ZLKa/a;)V", "onDetachedFromWindow", "Landroid/net/Uri;", "uri", "onFirstFrame", "onError", "onCompletion", "z0", "(Landroid/net/Uri;ZLKa/a;LKa/a;LKa/a;)V", "Landroidx/media3/exoplayer/ExoPlayer;", "e0", "()Landroidx/media3/exoplayer/ExoPlayer;", "d0", "g0", "(LL7/v;LL7/f;ZLjava/lang/String;)V", "X", "(LL7/v;LL7/f;Z)I", "b0", "(Lsa/c;LL7/v;LL7/f;)Ljava/lang/String;", "c0", "(Lsa/c;ZLL7/v;LL7/f;)Ljava/lang/String;", "V", "(LL7/v;LL7/f;)Ljava/lang/String;", "S", "Z", "Lt7/l3;", "y", "Lt7/l3;", "binding", "z", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/ui/PlayerView;", "A", "Landroidx/media3/ui/PlayerView;", "playerView", "LJ0/A$d;", "B", "LJ0/A$d;", "currentListener", "C", "isVideoPlayError", "D", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "E", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInVideoView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean isVideoPlayError;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private SmartKeyRealmObject smartKey;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4998l3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f45452c;

        static {
            int[] iArr = new int[EnumC1439f.values().length];
            try {
                iArr[EnumC1439f.DISCOVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1439f.WISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45450a = iArr;
            int[] iArr2 = new int[EnumC1461v.values().length];
            try {
                iArr2[EnumC1461v.DAH.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC1461v.DHM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC1461v.TDH.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1461v.TSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1461v.DCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1461v.FSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f45451b = iArr2;
            int[] iArr3 = new int[p246sa.c.values().length];
            try {
                iArr3[p246sa.c.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[p246sa.c.AFTER_CHECK_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[p246sa.c.KEY_PREPARATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[p246sa.c.KEY_BEFORE_DOWNLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[p246sa.c.ATTENTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[p246sa.c.KEY_COMPLETED_DOWNLOAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[p246sa.c.KEY_DONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[p246sa.c.UNLOCK_START.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[p246sa.c.SEARCH_LOCK.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[p246sa.c.SEARCHED_LOCK.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[p246sa.c.UNLOCKING.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[p246sa.c.UNLOCKING_SUCCESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[p246sa.c.UNLOCKING_ERROR_NO_SEARCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[p246sa.c.UNLOCKING_ERROR_SEARCHED.ordinal()] = 14;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[p246sa.c.UNLOCKING_CANCEL.ordinal()] = 15;
            } catch (NoSuchFieldError unused23) {
            }
            f45452c = iArr3;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInVideoView.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/OnlineCheckInVideoView$c", "LJ0/A$d;", "Lza/G;", "Z", "()V", "", "playbackState", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements A.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a<G> f45453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f45454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<G> f45455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a<G> f45456d;

        c(a<G> aVar, boolean z10, a<G> aVar2, a<G> aVar3) {
            this.f45453a = aVar;
            this.f45454b = z10;
            this.f45455c = aVar2;
            this.f45456d = aVar3;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (this.f45454b || playbackState != 4) {
                return;
            }
            this.f45455c.invoke();
        }

        @Override // J0.A.d
        public void Z() {
            this.f45453a.invoke();
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            this.f45456d.invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final String S(EnumC1461v hotelCode, EnumC1439f buildingCode) {
        switch (hotelCode == null ? -1 : b.f45451b[hotelCode.ordinal()]) {
            case 1:
                int i10 = R$raw.oc_check_in_dah;
                Context context = getContext();
                C4448t.e(context, "getContext(...)");
                return R0.d(i10, context);
            case 2:
                int i11 = R$raw.oc_check_in_dhm;
                Context context2 = getContext();
                C4448t.e(context2, "getContext(...)");
                return R0.d(i11, context2);
            case 3:
                int i12 = R$raw.oc_check_in_tdh;
                Context context3 = getContext();
                C4448t.e(context3, "getContext(...)");
                return R0.d(i12, context3);
            case 4:
                int i13 = R$raw.oc_check_in_tsh;
                Context context4 = getContext();
                C4448t.e(context4, "getContext(...)");
                return R0.d(i13, context4);
            case 5:
                return T(buildingCode, this);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                int i14 = R$raw.oc_check_in_fsh;
                Context context5 = getContext();
                C4448t.e(context5, "getContext(...)");
                return R0.d(i14, context5);
            default:
                return "";
        }
    }

    private static final String T(EnumC1439f enumC1439f, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i10 = enumC1439f == null ? -1 : b.f45450a[enumC1439f.ordinal()];
        if (i10 == -1 || i10 == 1) {
            int i11 = R$raw.oc_check_in_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C4448t.e(context, "getContext(...)");
            return R0.d(i11, context);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = R$raw.oc_check_in_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C4448t.e(context2, "getContext(...)");
        return R0.d(i12, context2);
    }

    private final String V(EnumC1461v hotelCode, EnumC1439f buildingCode) {
        switch (hotelCode == null ? -1 : b.f45451b[hotelCode.ordinal()]) {
            case 1:
                int i10 = R$raw.oc_check_in_tutorial_dah;
                Context context = getContext();
                C4448t.e(context, "getContext(...)");
                return R0.d(i10, context);
            case 2:
                int i11 = R$raw.oc_check_in_tutorial_dhm;
                Context context2 = getContext();
                C4448t.e(context2, "getContext(...)");
                return R0.d(i11, context2);
            case 3:
                int i12 = R$raw.oc_check_in_tutorial_tdh;
                Context context3 = getContext();
                C4448t.e(context3, "getContext(...)");
                return R0.d(i12, context3);
            case 4:
                int i13 = R$raw.oc_check_in_tutorial_tsh;
                Context context4 = getContext();
                C4448t.e(context4, "getContext(...)");
                return R0.d(i13, context4);
            case 5:
                return W(buildingCode, this);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                int i14 = R$raw.oc_check_in_tutorial_fsh;
                Context context5 = getContext();
                C4448t.e(context5, "getContext(...)");
                return R0.d(i14, context5);
            default:
                return "";
        }
    }

    private static final String W(EnumC1439f enumC1439f, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i10 = enumC1439f == null ? -1 : b.f45450a[enumC1439f.ordinal()];
        if (i10 == -1 || i10 == 1) {
            int i11 = R$raw.oc_check_in_tutorial_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C4448t.e(context, "getContext(...)");
            return R0.d(i11, context);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = R$raw.oc_check_in_tutorial_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C4448t.e(context2, "getContext(...)");
        return R0.d(i12, context2);
    }

    private final int X(EnumC1461v hotelCode, EnumC1439f buildingCode, boolean isVip) {
        switch (hotelCode == null ? -1 : b.f45451b[hotelCode.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 1:
                return isVip ? R$drawable.oc_magic_stand_by_vip_still_dah : R$drawable.oc_magic_stand_by_still_dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 2:
                return isVip ? R$drawable.oc_magic_stand_by_vip_still_dhm : R$drawable.oc_magic_stand_by_still_dhm;
            case 3:
                return isVip ? R$drawable.oc_magic_stand_by_vip_still_tdh : R$drawable.oc_magic_stand_by_still_tdh;
            case 4:
                return R$drawable.oc_magic_stand_by_still_tsh;
            case 5:
                return Y(buildingCode);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return isVip ? R$drawable.oc_magic_stand_by_vip_still_fsh : R$drawable.oc_magic_stand_by_still_fsh;
        }
    }

    private static final int Y(EnumC1439f enumC1439f) {
        int i10 = enumC1439f == null ? -1 : b.f45450a[enumC1439f.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$drawable.oc_magic_stand_by_still_dch_disover;
        }
        if (i10 == 2) {
            return R$drawable.oc_magic_stand_by_still_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String Z(EnumC1461v hotelCode, EnumC1439f buildingCode) {
        switch (hotelCode == null ? -1 : b.f45451b[hotelCode.ordinal()]) {
            case 1:
                int i10 = R$raw.oc_stand_by_dah;
                Context context = getContext();
                C4448t.e(context, "getContext(...)");
                return R0.d(i10, context);
            case 2:
                int i11 = R$raw.oc_stand_by_dhm;
                Context context2 = getContext();
                C4448t.e(context2, "getContext(...)");
                return R0.d(i11, context2);
            case 3:
                int i12 = R$raw.oc_stand_by_tdh;
                Context context3 = getContext();
                C4448t.e(context3, "getContext(...)");
                return R0.d(i12, context3);
            case 4:
                int i13 = R$raw.oc_stand_by_tsh;
                Context context4 = getContext();
                C4448t.e(context4, "getContext(...)");
                return R0.d(i13, context4);
            case 5:
                return a0(buildingCode, this);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                int i14 = R$raw.oc_stand_by_fsh;
                Context context5 = getContext();
                C4448t.e(context5, "getContext(...)");
                return R0.d(i14, context5);
            default:
                return "";
        }
    }

    private static final String a0(EnumC1439f enumC1439f, OnlineCheckInVideoView onlineCheckInVideoView) {
        int i10 = enumC1439f == null ? -1 : b.f45450a[enumC1439f.ordinal()];
        if (i10 == -1 || i10 == 1) {
            int i11 = R$raw.oc_stand_by_dch_discover;
            Context context = onlineCheckInVideoView.getContext();
            C4448t.e(context, "getContext(...)");
            return R0.d(i11, context);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = R$raw.oc_stand_by_dch_wish;
        Context context2 = onlineCheckInVideoView.getContext();
        C4448t.e(context2, "getContext(...)");
        return R0.d(i12, context2);
    }

    private final String b0(p246sa.c onlineCheckInStep, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        int i10 = b.f45452c[onlineCheckInStep.ordinal()];
        if (i10 == 1) {
            return V(hotelCode, buildingCode);
        }
        if (i10 == 2) {
            return S(hotelCode, buildingCode);
        }
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            return Z(hotelCode, buildingCode);
        }
        throw new IllegalArgumentException();
    }

    private final String c0(p246sa.c onlineCheckInStep, boolean isVip, EnumC1461v hotelCode, EnumC1439f buildingCode) {
        String str;
        String value = null;
        if (hotelCode == EnumC1461v.DCH) {
            if (buildingCode != null) {
                value = buildingCode.getValue();
            }
        } else if (hotelCode != null) {
            value = hotelCode.getValue();
        }
        if (value == null) {
            return "";
        }
        switch (b.f45452c[onlineCheckInStep.ordinal()]) {
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "oc_magic";
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "oc_magic_stand_by";
                break;
            case e.BYTES_FIELD_NUMBER /* 8 */:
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
        sb2.append("_" + value + ".mp4");
        return sb2.toString();
    }

    private final void d0() {
        ExoPlayer exoPlayer;
        A.d dVar = this.currentListener;
        if (dVar != null && (exoPlayer = this.player) != null) {
            exoPlayer.m0(dVar);
        }
        this.currentListener = null;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.a();
        }
        this.player = null;
        this.playerView.setPlayer(null);
    }

    private final ExoPlayer e0() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer;
        }
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C5746u.a(context);
        this.player = exoPlayerA;
        this.playerView.setPlayer(exoPlayerA);
        return exoPlayerA;
    }

    private final void g0(EnumC1461v hotelCode, EnumC1439f buildingCode, boolean isVip, String operationMessage) {
        View viewLoading = this.binding.f53676B;
        C4448t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        this.binding.f53678x.setImageResource(X(hotelCode, buildingCode, isVip));
        ImageView image = this.binding.f53678x;
        C4448t.e(image, "image");
        if (image.getVisibility() == 8) {
            ImageView image2 = this.binding.f53678x;
            C4448t.e(image2, "image");
            s1.H(image2, R$animator.fade_in, 0, 0, null, new a() { // from class: B9.v
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.h0(this.f784a);
                }
            }, 12, null);
        }
        TextView messageOperation = this.binding.f53679y;
        C4448t.e(messageOperation, "messageOperation");
        f1.j(messageOperation, operationMessage);
        if (operationMessage != null) {
            TextView messageOperation2 = this.binding.f53679y;
            C4448t.e(messageOperation2, "messageOperation");
            if (messageOperation2.getVisibility() == 8) {
                TextView messageOperation3 = this.binding.f53679y;
                C4448t.e(messageOperation3, "messageOperation");
                s1.H(messageOperation3, R$animator.fade_in, 0, 0, null, null, 28, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(OnlineCheckInVideoView onlineCheckInVideoView) {
        onlineCheckInVideoView.playerView.setVisibility(8);
        return G.f62060a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k0(OnlineCheckInVideoView onlineCheckInVideoView, p246sa.c cVar, EnumC1461v enumC1461v, EnumC1439f enumC1439f, boolean z10, String str, boolean z11, a aVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i10 & 32) != 0) {
            z11 = false;
        }
        onlineCheckInVideoView.i0(cVar, enumC1461v, enumC1439f, z10, str2, z11, (i10 & 64) != 0 ? new a() { // from class: B9.C
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.o0();
            }
        } : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l0(OnlineCheckInVideoView onlineCheckInVideoView, p246sa.c cVar, String str, boolean z10, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            aVar = new a() { // from class: B9.B
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.n0();
                }
            };
        }
        onlineCheckInVideoView.j0(cVar, str, z10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(OnlineCheckInVideoView onlineCheckInVideoView, EnumC1461v enumC1461v, EnumC1439f enumC1439f, boolean z10, String str, a aVar) {
        onlineCheckInVideoView.isVideoPlayError = true;
        onlineCheckInVideoView.g0(enumC1461v, enumC1439f, z10, str);
        aVar.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.f53676B;
        C4448t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.f62060a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r0(OnlineCheckInVideoView onlineCheckInVideoView, p246sa.c cVar, boolean z10, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            aVar = new a() { // from class: B9.y
                @Override // Ka.a
                public final Object invoke() {
                    return OnlineCheckInVideoView.s0();
                }
            };
        }
        onlineCheckInVideoView.q0(cVar, z10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.f53676B;
        C4448t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(OnlineCheckInVideoView onlineCheckInVideoView, a aVar) {
        onlineCheckInVideoView.isVideoPlayError = true;
        aVar.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(OnlineCheckInVideoView onlineCheckInVideoView) {
        View viewLoading = onlineCheckInVideoView.binding.f53676B;
        C4448t.e(viewLoading, "viewLoading");
        viewLoading.setVisibility(8);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0() {
        return G.f62060a;
    }

    private final void z0(Uri uri, boolean isLooping, a<G> onFirstFrame, a<G> onError, a<G> onCompletion) {
        ExoPlayer exoPlayerE0 = e0();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerE0.m0(dVar);
        }
        c cVar = new c(onFirstFrame, isLooping, onCompletion, onError);
        this.currentListener = cVar;
        exoPlayerE0.h0(cVar);
        exoPlayerE0.T(isLooping ? 1 : 0);
        exoPlayerE0.H0(u.b(uri));
        exoPlayerE0.t();
        exoPlayerE0.y();
    }

    public final SmartKeyRealmObject f0() {
        SmartKeyRealmObject smartKeyRealmObject = this.smartKey;
        if (smartKeyRealmObject == null) {
            com.google.firebase.crashlytics.a.a().d(new Exception(O.b(OnlineCheckInVideoView.class).getSimpleName() + " - SmartKeyRealmObject is Null"));
        }
        return smartKeyRealmObject;
    }

    public final void i0(p246sa.c onlineCheckInStep, final EnumC1461v hotelCode, final EnumC1439f buildingCode, final boolean isVip, final String operationMessage, boolean isLooping, final a<G> completionCallback) {
        C4448t.f(onlineCheckInStep, "onlineCheckInStep");
        C4448t.f(completionCallback, "completionCallback");
        if (!g.f51057a.l0(hotelCode, buildingCode, isVip) || this.isVideoPlayError) {
            g0(hotelCode, buildingCode, isVip, operationMessage);
            completionCallback.invoke();
            return;
        }
        TextView unlockMessageText = this.binding.f53675A;
        C4448t.e(unlockMessageText, "unlockMessageText");
        unlockMessageText.setVisibility(onlineCheckInStep == p246sa.c.UNLOCK_START || onlineCheckInStep == p246sa.c.SEARCH_LOCK ? 0 : 8);
        Uri uriFromFile = Uri.fromFile(new File(c0(onlineCheckInStep, isVip, hotelCode, buildingCode)));
        C4448t.e(uriFromFile, "fromFile(...)");
        z0(uriFromFile, isLooping, new a() { // from class: B9.D
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.p0(this.f756a);
            }
        }, new a() { // from class: B9.E
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.m0(this.f757a, hotelCode, buildingCode, isVip, operationMessage, completionCallback);
            }
        }, completionCallback);
    }

    public final void j0(p246sa.c onlineCheckInStep, String operationMessage, boolean isLooping, a<G> completionCallback) {
        C4448t.f(onlineCheckInStep, "onlineCheckInStep");
        C4448t.f(completionCallback, "completionCallback");
        SmartKeyRealmObject smartKeyRealmObjectF0 = f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        i0(onlineCheckInStep, smartKeyRealmObjectF0.Nn(), smartKeyRealmObjectF0.Gn(), smartKeyRealmObjectF0.bo(), operationMessage, isLooping, completionCallback);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d0();
    }

    public final void q0(p246sa.c onlineCheckInStep, boolean isLooping, final a<G> completionCallback) {
        C4448t.f(onlineCheckInStep, "onlineCheckInStep");
        C4448t.f(completionCallback, "completionCallback");
        SmartKeyRealmObject smartKeyRealmObjectF0 = f0();
        if (smartKeyRealmObjectF0 == null) {
            return;
        }
        Uri uri = Uri.parse(b0(onlineCheckInStep, smartKeyRealmObjectF0.Nn(), smartKeyRealmObjectF0.Gn()));
        C4448t.e(uri, "parse(...)");
        z0(uri, isLooping, new a() { // from class: B9.z
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.t0(this.f785a);
            }
        }, new a() { // from class: B9.A
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.u0(this.f754a, completionCallback);
            }
        }, completionCallback);
    }

    public final void setSmartKey(SmartKeyRealmObject smartKey) {
        C4448t.f(smartKey, "smartKey");
        this.smartKey = smartKey;
    }

    public final void v0() {
        int i10 = R$raw.oc_unlock_tutorial;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        Uri uri = Uri.parse(R0.d(i10, context));
        C4448t.e(uri, "parse(...)");
        z0(uri, true, new a() { // from class: B9.u
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.w0(this.f783a);
            }
        }, new a() { // from class: B9.w
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.x0();
            }
        }, new a() { // from class: B9.x
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInVideoView.y0();
            }
        });
    }

    public /* synthetic */ OnlineCheckInVideoView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInVideoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC4998l3 abstractC4998l3 = (AbstractC4998l3) f.e(LayoutInflater.from(context), R$layout.custom_smart_check_in_video, this, true);
        this.binding = abstractC4998l3;
        this.playerView = abstractC4998l3.f53680z;
    }
}
