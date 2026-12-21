package co.ujet.android.app.chat;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.R;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.email.EmailPresenter;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.BackButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.StyleUtil;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/chat/UjetChatActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetChatActivity extends UjetBaseActivity {
    public static final /* synthetic */ int i = 0;
    public String g;
    public boolean h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/chat/UjetChatActivity$Companion;", "", "", "EXTRA_ERROR_CODE", "Ljava/lang/String;", "EXTRA_ERROR_MESSAGE", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!ServiceUtil.a(context, UjetChatService.class)) {
                Logger.f("Try to start chat activity without chat service", new Object[0]);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) UjetChatActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            intent.addFlags(65536);
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Intent intent) {
        if (intent == null || !intent.hasExtra("error_code")) {
            return;
        }
        int intExtra = intent.getIntExtra("error_code", 0);
        String stringExtra = intent.hasExtra("error_message") ? intent.getStringExtra("error_message") : null;
        if (intExtra != 409 || stringExtra == null || stringExtra.length() <= 0) {
            this.h = false;
            stringExtra = getString(R.string.ujet_error_chat_connect_fail_android);
        } else {
            this.h = true;
        }
        this.g = stringExtra;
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
        Boolean visible;
        ChatStyles chatStyles;
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_chat);
        setTheme(R.style.Theme_UjetButton_GroupedQuickReplyListButton);
        Toolbar toolbarFindViewById = findViewById(R.id.toolbar);
        toolbarFindViewById.setBackgroundColor(i2().getColorPrimary());
        setSupportActionBar(toolbarFindViewById);
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            UjetStylesOptions customStylesOptions = UjetStyle.INSTANCE.getInstance(applicationContext, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getCustomStylesOptions();
            BackButtonStyle backButton = (customStylesOptions == null || (chatStyles = customStylesOptions.getChatStyles()) == null) ? null : chatStyles.getBackButton();
            boolean zBooleanValue = (backButton == null || (visible = backButton.getVisible()) == null) ? true : visible.booleanValue();
            int drawableResIdByName = StyleUtil.INSTANCE.getDrawableResIdByName(applicationContext, backButton != null ? backButton.getImage() : null);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                String string = getString(R.string.ujet_chat_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_title)");
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String upperCase = string.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                supportActionBar.setTitle(upperCase);
                supportActionBar.setDisplayHomeAsUpEnabled(zBooleanValue);
                if (drawableResIdByName != 0) {
                    try {
                        Drawable drawable = AppCompatResources.getDrawable(applicationContext, drawableResIdByName);
                        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        supportActionBar.setHomeAsUpIndicator(new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(((BitmapDrawable) drawable).getBitmap(), 50, 50, true)));
                    } catch (Exception unused) {
                        supportActionBar.setHomeAsUpIndicator(drawableResIdByName);
                    }
                }
            }
        }
        getWindow().setStatusBarColor(i2().getColorPrimary());
        a(getIntent());
        if (getSupportFragmentManager().findFragmentByTag("ChatFragment") == null) {
            FragmentTransaction customAnimations = getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.ujet_anim_slide_out_left, R.anim.ujet_anim_slide_in_right);
            int i2 = R.id.fragment_container;
            int i3 = ChatFragment.I0;
            String str = this.g;
            boolean z = this.h;
            ChatFragment chatFragment = new ChatFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("error_message", str);
            bundle2.putBoolean("error_type", z);
            chatFragment.setArguments(bundle2);
            customAnimations.add(i2, chatFragment, "ChatFragment").commit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, TextModalViewModel.CODE_POINT_EVENT);
        if (i2 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i2, keyEvent);
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("EmailFragment");
        if (fragmentFindFragmentByTag instanceof EmailFragment) {
            EmailFragment emailFragment = (EmailFragment) fragmentFindFragmentByTag;
            if (i2 == 4) {
                EmailPresenter emailPresenter = emailFragment.e;
                if (emailPresenter != null) {
                    emailPresenter.e();
                }
            } else {
                emailFragment.getClass();
            }
        } else if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
        return true;
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Logger.d("Started the chat activity with new intent", new Object[0]);
        a(intent);
        FragmentTransaction customAnimations = getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.ujet_anim_slide_out_left, R.anim.ujet_anim_slide_in_right);
        Intrinsics.checkNotNullExpressionValue(customAnimations, "supportFragmentManager\n …ujet_anim_slide_in_right)");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("ChatFragment");
        if (fragmentFindFragmentByTag != null) {
            customAnimations.remove(fragmentFindFragmentByTag);
        }
        int i2 = R.id.fragment_container;
        int i3 = ChatFragment.I0;
        String str = this.g;
        boolean z = this.h;
        ChatFragment chatFragment = new ChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("error_message", str);
        bundle.putBoolean("error_type", z);
        chatFragment.setArguments(bundle);
        customAnimations.add(i2, chatFragment, "ChatFragment").commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onSupportNavigateUp() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
        return true;
    }
}
