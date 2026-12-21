package jp.tokyodisneyresort.portalapp.ui.fcm;

import X8.ExperienceShareMessageEvent;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ExperienceShareMessageService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/ExperienceShareMessageService;", "Landroid/app/IntentService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lza/G;", "onHandleIntent", "(Landroid/content/Intent;)V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareMessageService extends IntentService {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fcm.ExperienceShareMessageService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperienceShareMessageService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fcm/ExperienceShareMessageService$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "title", "message", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_EXPERIENCE_SHARE_TITLE", "Ljava/lang/String;", "KEY_EXPERIENCE_SHARE_MESSAGE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String title, String message) {
            C4448t.f(context, "context");
            C4448t.f(title, "title");
            Intent intent = new Intent(context, (Class<?>) ExperienceShareMessageService.class);
            intent.putExtra("key_experience_share_title", title);
            intent.putExtra("key_experience_share_message", message);
            return intent;
        }

        private Companion() {
        }
    }

    public ExperienceShareMessageService() {
        super("ExperienceShareMessageService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("key_experience_share_title") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("key_experience_share_message") : null;
        if (stringExtra == null || stringExtra2 == null) {
            return;
        }
        W8.a.f12775a.b(new ExperienceShareMessageEvent(stringExtra, stringExtra2));
    }
}
