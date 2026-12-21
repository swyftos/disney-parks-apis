package co.ujet.android.service.call;

import android.content.Context;
import android.webkit.URLUtil;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.audio.AudioPlayer;
import co.ujet.android.common.util.NetworkUtil;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/call/CallAudibleMessagePlayer;", "", "Companion", "OnCompletionListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallAudibleMessagePlayer {
    public final Context a;
    public final AudioPlayer b;
    public int c;
    public boolean d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public int k;
    public int l;
    public int m;
    public String n;
    public OnCompletionListener o;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lco/ujet/android/service/call/CallAudibleMessagePlayer$Companion;", "", "", "FILE_STATUS_DOWNLOADED", "I", "FILE_STATUS_DOWNLOADING", "FILE_STATUS_DOWNLOAD_FAILED", "FILE_STATUS_READY", "PLAY_STATUS_PLAYING_CONNECTING", "PLAY_STATUS_PLAYING_RECORDING", "PLAY_STATUS_PLAYING_WAITING", "PLAY_STATUS_READY", "PLAY_STATUS_STOPPED", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallAudibleMessagePlayer$OnCompletionListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface OnCompletionListener {
        void a();
    }

    public CallAudibleMessagePlayer(Context context, UseCaseHandler useCaseHandler, GetAudibleMessages getAudibleMessages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.a = applicationContext;
        this.b = new AudioPlayer();
        this.c = 1;
        this.k = 1;
        this.l = 1;
        this.m = 1;
        useCaseHandler.a(getAudibleMessages, new GetAudibleMessages.RequestValues(false), new UseCase.UseCaseCallback<GetAudibleMessages.ResponseValue>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$downloadAudibleMessages$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                String strA;
                GetAudibleMessages.ResponseValue responseValue = (GetAudibleMessages.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                AudibleMessages audibleMessages = responseValue.a;
                this.a.e = audibleMessages.c().a();
                this.a.f = audibleMessages.g().a();
                CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
                AudibleMessages.AudibleMessage audibleMessageH = audibleMessages.h();
                if (audibleMessageH == null || (strA = audibleMessageH.a()) == null) {
                    strA = audibleMessages.d().a();
                }
                callAudibleMessagePlayer.g = strA;
                final CallAudibleMessagePlayer callAudibleMessagePlayer2 = this.a;
                callAudibleMessagePlayer2.k = 2;
                NetworkUtil.a(callAudibleMessagePlayer2.e, new File(callAudibleMessagePlayer2.a.getApplicationContext().getCacheDir().getAbsolutePath(), URLUtil.guessFileName(callAudibleMessagePlayer2.e, null, null)).getAbsolutePath(), 10000, new TaskCallback<String>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$downloadConnectingAudioFile$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        CallAudibleMessagePlayer callAudibleMessagePlayer3 = callAudibleMessagePlayer2;
                        callAudibleMessagePlayer3.k = 4;
                        callAudibleMessagePlayer3.b();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(String str) {
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(str2, "fileName");
                        CallAudibleMessagePlayer callAudibleMessagePlayer3 = callAudibleMessagePlayer2;
                        callAudibleMessagePlayer3.h = str2;
                        callAudibleMessagePlayer3.k = 3;
                        callAudibleMessagePlayer3.b();
                    }
                });
                final CallAudibleMessagePlayer callAudibleMessagePlayer3 = this.a;
                callAudibleMessagePlayer3.l = 2;
                NetworkUtil.a(callAudibleMessagePlayer3.f, new File(callAudibleMessagePlayer3.a.getApplicationContext().getCacheDir().getAbsolutePath(), URLUtil.guessFileName(callAudibleMessagePlayer3.f, null, null)).getAbsolutePath(), 10000, new TaskCallback<String>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$downloadRecordingAudioFile$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        CallAudibleMessagePlayer callAudibleMessagePlayer4 = callAudibleMessagePlayer3;
                        callAudibleMessagePlayer4.l = 4;
                        callAudibleMessagePlayer4.c();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(String str) {
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(str2, "fileName");
                        CallAudibleMessagePlayer callAudibleMessagePlayer4 = callAudibleMessagePlayer3;
                        callAudibleMessagePlayer4.i = str2;
                        callAudibleMessagePlayer4.l = 3;
                        callAudibleMessagePlayer4.c();
                    }
                });
                final CallAudibleMessagePlayer callAudibleMessagePlayer4 = this.a;
                callAudibleMessagePlayer4.m = 2;
                NetworkUtil.a(callAudibleMessagePlayer4.g, new File(callAudibleMessagePlayer4.a.getApplicationContext().getCacheDir().getAbsolutePath(), URLUtil.guessFileName(callAudibleMessagePlayer4.g, null, null)).getAbsolutePath(), AnalyticsConstants.Default.DEFAULT_LIFECYCLE_SESSION_TIMEOUT, new TaskCallback<String>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$downloadWaitingAudioFile$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        CallAudibleMessagePlayer callAudibleMessagePlayer5 = callAudibleMessagePlayer4;
                        callAudibleMessagePlayer5.m = 4;
                        callAudibleMessagePlayer5.d();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(String str) {
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(str2, "fileName");
                        CallAudibleMessagePlayer callAudibleMessagePlayer5 = callAudibleMessagePlayer4;
                        callAudibleMessagePlayer5.j = str2;
                        callAudibleMessagePlayer5.m = 3;
                        callAudibleMessagePlayer5.d();
                    }
                });
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
                callAudibleMessagePlayer.k = 4;
                callAudibleMessagePlayer.l = 4;
                callAudibleMessagePlayer.m = 4;
                callAudibleMessagePlayer.b();
            }
        });
    }

    public final void b() {
        if (this.c != 2) {
            return;
        }
        int i = this.k;
        if (i == 3) {
            AudioPlayer audioPlayer = this.b;
            if (audioPlayer != null) {
                audioPlayer.a(this.h, false, new TaskCallback<Void>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$tryToPlayConnectingAudioFile$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
                        callAudibleMessagePlayer.c = 3;
                        if (callAudibleMessagePlayer.d) {
                            callAudibleMessagePlayer.c();
                        } else {
                            callAudibleMessagePlayer.a();
                        }
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(Void r1) {
                        CallAudibleMessagePlayer callAudibleMessagePlayer = this.a;
                        callAudibleMessagePlayer.c = 3;
                        if (callAudibleMessagePlayer.d) {
                            callAudibleMessagePlayer.c();
                        } else {
                            callAudibleMessagePlayer.a();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (i == 4) {
            this.c = 3;
            if (this.d) {
                c();
            } else {
                a();
            }
        }
    }

    public final void c() {
        if (this.c != 3) {
            return;
        }
        int i = this.l;
        if (i != 3) {
            if (i == 4) {
                a();
            }
        } else {
            AudioPlayer audioPlayer = this.b;
            if (audioPlayer != null) {
                audioPlayer.a(this.i, false, new TaskCallback<Void>() { // from class: co.ujet.android.service.call.CallAudibleMessagePlayer$tryToPlayRecordingAudioFile$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        this.a.a();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(Void r1) {
                        this.a.a();
                    }
                });
            }
        }
    }

    public final void d() {
        Unit unit;
        AudioPlayer audioPlayer;
        if (this.c != 4) {
            return;
        }
        String str = this.n;
        if (str == null || (audioPlayer = this.b) == null) {
            unit = null;
        } else {
            audioPlayer.a(str, new CallAudibleMessagePlayer$tryToPlayWaitingAudioFile$1$1(this));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            int i = this.m;
            if (i != 3) {
                if (i == 4) {
                    this.c = 5;
                }
            } else {
                AudioPlayer audioPlayer2 = this.b;
                if (audioPlayer2 != null) {
                    audioPlayer2.a(this.j, true, new CallAudibleMessagePlayer$tryToPlayGlobalWaitMusic$1(this));
                }
            }
        }
    }

    public final void a() {
        this.c = 4;
        d();
        OnCompletionListener onCompletionListener = this.o;
        if (onCompletionListener != null) {
            onCompletionListener.a();
        }
    }
}
