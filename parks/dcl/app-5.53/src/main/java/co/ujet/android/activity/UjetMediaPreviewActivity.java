package co.ujet.android.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.libs.easyvideoplayer.EasyVideoCallback;
import co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer;
import co.ujet.android.libs.logger.Logger;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/activity/UjetMediaPreviewActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Lco/ujet/android/libs/easyvideoplayer/EasyVideoCallback;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUjetMediaPreviewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetMediaPreviewActivity.kt\nco/ujet/android/activity/UjetMediaPreviewActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,143:1\n329#2,4:144\n*S KotlinDebug\n*F\n+ 1 UjetMediaPreviewActivity.kt\nco/ujet/android/activity/UjetMediaPreviewActivity\n*L\n44#1:144,4\n*E\n"})
public final class UjetMediaPreviewActivity extends UjetBaseActivity implements EasyVideoCallback {
    public EasyVideoPlayer g;
    public ImageView h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lco/ujet/android/activity/UjetMediaPreviewActivity$Companion;", "", "", "DELAY", "I", "", "KEY_POSITION", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetMediaPreviewActivity ujetMediaPreviewActivity, View view) {
        Intrinsics.checkNotNullParameter(ujetMediaPreviewActivity, "this$0");
        ujetMediaPreviewActivity.getClass();
        ActivityHelper.a(ujetMediaPreviewActivity);
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void b(EasyVideoPlayer easyVideoPlayer) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void c(EasyVideoPlayer easyVideoPlayer) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void d(EasyVideoPlayer easyVideoPlayer) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void e(EasyVideoPlayer easyVideoPlayer) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        EasyVideoPlayer easyVideoPlayer;
        Uri uriFromFile;
        String str;
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_media_preview);
        this.h = (ImageView) findViewById(R.id.imageView);
        EasyVideoPlayer easyVideoPlayer2 = (EasyVideoPlayer) findViewById(R.id.playbackView);
        if (easyVideoPlayer2 != null) {
            easyVideoPlayer2.setCallback(this);
        } else {
            easyVideoPlayer2 = null;
        }
        this.g = easyVideoPlayer2;
        ImageButton imageButton = (ImageButton) findViewById(R.id.cancel_button);
        if (imageButton != null) {
            imageButton.setContentDescription(getString(R.string.ujet_chat_form_close));
            ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
            Context context = imageButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
                ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                imageButton.setLayoutParams(marginLayoutParams);
            }
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.activity.UjetMediaPreviewActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UjetMediaPreviewActivity.a(this.f$0, view);
                }
            });
        }
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("photo");
        String stringExtra2 = intent.getStringExtra("video");
        String stringExtra3 = intent.getStringExtra("audio");
        if (stringExtra != null && stringExtra.length() > 0) {
            ImageView imageView = this.h;
            if (imageView != null) {
                Graffiti.INSTANCE.with(this).from(stringExtra).into(imageView);
            }
            EasyVideoPlayer easyVideoPlayer3 = this.g;
            if (easyVideoPlayer3 == null) {
                return;
            }
            easyVideoPlayer3.setVisibility(8);
            return;
        }
        if (stringExtra2 != null && stringExtra2.length() > 0) {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            easyVideoPlayer = this.g;
            if (easyVideoPlayer == null) {
                return;
            }
            uriFromFile = Uri.fromFile(new File(stringExtra2));
            str = "fromFile(File(videoFilename))";
        } else {
            if (stringExtra3 == null || stringExtra3.length() <= 0) {
                return;
            }
            ImageView imageView3 = this.h;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            easyVideoPlayer = this.g;
            if (easyVideoPlayer == null) {
                return;
            }
            uriFromFile = Uri.fromFile(new File(stringExtra3));
            str = "fromFile(File(audioFilename))";
        }
        Intrinsics.checkNotNullExpressionValue(uriFromFile, str);
        easyVideoPlayer.setSource(uriFromFile);
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onDestroy() {
        super.onDestroy();
        this.g = null;
        this.h = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRestoreInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        int i = bundle.getInt("position", 0);
        EasyVideoPlayer easyVideoPlayer = this.g;
        if (easyVideoPlayer != null) {
            easyVideoPlayer.setInitialPosition(i + 3000);
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        EasyVideoPlayer easyVideoPlayer = this.g;
        bundle.putInt("position", easyVideoPlayer != null ? easyVideoPlayer.getCurrentPosition() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer easyVideoPlayer, Exception exc) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
        Intrinsics.checkNotNullParameter(exc, "e");
        Toast.makeText((Context) this, R.string.ujet_common_error, 1).show();
        ActivityHelper.a(this);
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void b(EasyVideoPlayer easyVideoPlayer, Uri uri) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
        Intrinsics.checkNotNullParameter(uri, "source");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer easyVideoPlayer, Uri uri) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
        Intrinsics.checkNotNullParameter(uri, "source");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer easyVideoPlayer) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "player");
    }
}
