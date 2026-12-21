package jp.tokyodisneyresort.portalapp.ui.news;

import A8.b;
import H8.p0;
import L7.y0;
import O9.j;
import Q7.h;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.MessageDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.DetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.news.a;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4366d;
import jp.tokyodisneyresort.portalapp.utils.M;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.O;
import p283v8.ActionCreate;
import p283v8.v;
import p285va.P0;
import p296w8.U1;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: MessageDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u00102\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity;", "LH8/p0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroidx/constraintlayout/widget/ConstraintLayout;", "I4", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Lt7/O;", "E", "Lt7/O;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;)V", "store", "Lv8/d;", "G", "Lv8/d;", "J4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/U1;", "H", "Lw8/U1;", "H4", "()Lw8/U1;", "setActionCreator", "(Lw8/U1;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/utils/d;", "I", "Ljp/tokyodisneyresort/portalapp/utils/d;", "actionValue", "Lsa/n;", "J", "Lza/k;", "L4", "()Lsa/n;", "transitionType", "V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageDetailActivity extends p0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private O binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public MessageDetailScreenStore store;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U1 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private InterfaceC4366d actionValue;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: x9.s
        @Override // Ka.a
        public final Object invoke() {
            return MessageDetailActivity.S4(this.f60511a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MessageDetailActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "newsId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "KEY_MESSAGE_DETAIL_ID", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TPS_TOKEN", "ERROR_TAG_REQUEST_TPS_BASE_URL", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String newsId) {
            C4448t.f(context, "context");
            C4448t.f(newsId, "newsId");
            Intent intent = new Intent(context, (Class<?>) MessageDetailActivity.class);
            intent.putExtra("key_message_detail_id", newsId);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MessageDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: MessageDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements Ka.l<Intent, G> {
        c() {
        }

        public final void a(Intent intent) {
            C4448t.f(intent, "intent");
            MessageDetailActivity.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry f45355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MessageDetailActivity f45356c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45357a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f45358b;

            public a(View view, d dVar) {
                this.f45357a = view;
                this.f45358b = dVar;
            }

            public final void a(Long l10) {
                this.f45357a.setOnClickListener(this.f45358b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry, MessageDetailActivity messageDetailActivity) {
            this.f45354a = view;
            this.f45355b = brazeNewsEntry;
            this.f45356c = messageDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            InterfaceC4366d actionType;
            this.f45354a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45354a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45354a, this)));
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry = this.f45355b;
            if (brazeNewsEntry == null || (actionType = brazeNewsEntry.getActionType()) == null) {
                return;
            }
            if (actionType == C4372g.b.MESSAGE_DETAIL) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, this.f45356c, this.f45355b.getUrl(), false, n.c.f51690b, 4, null));
                return;
            }
            if (actionType == C4372g.b.WEB_VIEW) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, this.f45356c, this.f45355b.getUrl(), null, 4, null));
                return;
            }
            if (actionType == C4372g.b.OPEN_BY_BROWSER) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                P0.f57553a.m(this.f45356c, this.f45355b.getUrl(), this.f45356c.new c());
                return;
            }
            if (actionType == C4372g.b.WEB_VIEW_FOR_RESERVATION) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.startActivity(Tvc2WebViewActivity.INSTANCE.d(this.f45356c, this.f45355b.getUrl(), y0.TVC2_BUY_TICKET));
                return;
            }
            if (actionType == C4372g.b.WEB_VIEW_DETAIL_TPS) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.J4().b(new ActionCreate[]{this.f45356c.H4().h()}, v.FULL_SCREEN, "error_tag_request_tps_token");
                return;
            }
            if (actionType == C4372g.b.FACILITY_DETAIL_ATTRACTION) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.ATTRACTION)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.FACILITY_DETAIL_ENTERTAINMENT) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.ENTERTAINMENT)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.FACILITY_DETAIL_GREETING) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.GREETING)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.FACILITY_DETAIL_RESTAURANT) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.RESTAURANT)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.FACILITY_DETAIL_SHOP) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.SHOP)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.WEB_VIEW_FACILITY_RESTAURANT) {
                if (this.f45355b.getUrl() == null) {
                    return;
                }
                this.f45356c.actionValue = actionType;
                p283v8.d.c(this.f45356c.J4(), new ActionCreate[]{this.f45356c.H4().d(this.f45355b.getUrl(), h.RESTAURANT)}, null, null, 6, null);
                return;
            }
            if (actionType == C4372g.b.PHOTO_LIST) {
                MessageDetailActivity messageDetailActivity = this.f45356c;
                messageDetailActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, messageDetailActivity, j.MY_PHOTO, false, null, n.c.f51690b, 12, null));
            } else if (actionType == C4372g.b.BRAZE_CONTENT_CARDS) {
                this.f45356c.startActivity(new Intent(this.f45356c, (Class<?>) BrazeContentCardsActivity.class));
            }
        }
    }

    private final n L4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    public static final G M4(MessageDetailActivity messageDetailActivity, a.BrazeNewsEntry brazeNewsEntry) {
        String strA;
        O o10;
        boolean z10;
        Date startAt;
        O o11 = messageDetailActivity.binding;
        O o12 = null;
        if (o11 == null) {
            C4448t.w("binding");
            o11 = null;
        }
        TextView title = o11.f52586C;
        C4448t.e(title, "title");
        f1.j(title, brazeNewsEntry != null ? brazeNewsEntry.getTitle() : null);
        O o13 = messageDetailActivity.binding;
        if (o13 == null) {
            C4448t.w("binding");
            o13 = null;
        }
        TextView startAtTextView = o13.f52585B;
        C4448t.e(startAtTextView, "startAtTextView");
        if (brazeNewsEntry == null || (startAt = brazeNewsEntry.getStartAt()) == null) {
            strA = null;
        } else {
            String string = messageDetailActivity.getString(R$string.label_date_format_1);
            C4448t.e(string, "getString(...)");
            strA = jp.tokyodisneyresort.portalapp.utils.O.a(startAt, string);
        }
        f1.j(startAtTextView, strA);
        O o14 = messageDetailActivity.binding;
        if (o14 == null) {
            C4448t.w("binding");
            o14 = null;
        }
        TextView detailsTextView = o14.f52591z;
        C4448t.e(detailsTextView, "detailsTextView");
        f1.j(detailsTextView, brazeNewsEntry != null ? brazeNewsEntry.getDetail() : null);
        if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == C4372g.b.PHOTO_LIST) {
            o10 = messageDetailActivity.binding;
            if (o10 == null) {
                C4448t.w("binding");
                o10 = null;
            }
            Button detailStepButton = o10.f52590y;
            C4448t.e(detailStepButton, "detailStepButton");
            detailStepButton.setVisibility(0);
        } else {
            if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == C4372g.b.BRAZE_CONTENT_CARDS) {
                o10 = messageDetailActivity.binding;
                if (o10 == null) {
                    C4448t.w("binding");
                    o10 = null;
                }
                Button detailStepButton2 = o10.f52590y;
                C4448t.e(detailStepButton2, "detailStepButton");
                detailStepButton2.setVisibility(0);
            } else {
                O o15 = messageDetailActivity.binding;
                if (o15 == null) {
                    C4448t.w("binding");
                    o15 = null;
                }
                Button detailStepButton3 = o15.f52590y;
                C4448t.e(detailStepButton3, "detailStepButton");
                String url = brazeNewsEntry != null ? brazeNewsEntry.getUrl() : null;
                if (url == null || url.length() == 0) {
                    z10 = true;
                } else {
                    if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                detailStepButton3.setVisibility(z10 ? 8 : 0);
            }
        }
        O o16 = messageDetailActivity.binding;
        if (o16 == null) {
            C4448t.w("binding");
        } else {
            o12 = o16;
        }
        Button detailStepButton4 = o12.f52590y;
        C4448t.e(detailStepButton4, "detailStepButton");
        detailStepButton4.setOnClickListener(new d(detailStepButton4, brazeNewsEntry, messageDetailActivity));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(MessageDetailActivity messageDetailActivity, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(messageDetailActivity.J4(), new ActionCreate[]{messageDetailActivity.H4().g()}, null, "error_tag_request_tps_base_url", 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(MessageDetailActivity messageDetailActivity, String it) {
        C4448t.f(it, "it");
        TpsWebViewActivity.Companion companion = TpsWebViewActivity.INSTANCE;
        String strE = messageDetailActivity.K4().L().e();
        a.BrazeNewsEntry brazeNewsEntryE = messageDetailActivity.K4().J().e();
        messageDetailActivity.startActivity(companion.b(messageDetailActivity, strE, brazeNewsEntryE != null ? brazeNewsEntryE.getUrl() : null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(MessageDetailActivity messageDetailActivity, String it) {
        C4448t.f(it, "it");
        messageDetailActivity.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, messageDetailActivity, it, null, 4, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(MessageDetailActivity messageDetailActivity, M7.a it) {
        h hVar;
        C4448t.f(it, "it");
        InterfaceC4366d interfaceC4366d = messageDetailActivity.actionValue;
        InterfaceC4366d interfaceC4366d2 = null;
        if (interfaceC4366d == null) {
            C4448t.w("actionValue");
            interfaceC4366d = null;
        }
        if (interfaceC4366d == C4372g.b.WEB_VIEW_FACILITY_RESTAURANT) {
            p283v8.d.c(messageDetailActivity.J4(), new ActionCreate[]{messageDetailActivity.H4().f(it.a4())}, null, null, 6, null);
            return G.f62060a;
        }
        InterfaceC4366d interfaceC4366d3 = messageDetailActivity.actionValue;
        if (interfaceC4366d3 == null) {
            C4448t.w("actionValue");
        } else {
            interfaceC4366d2 = interfaceC4366d3;
        }
        if (interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_ATTRACTION) {
            hVar = h.ATTRACTION;
        } else if (interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_ENTERTAINMENT) {
            hVar = h.ENTERTAINMENT;
        } else if (interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_GREETING) {
            hVar = h.GREETING;
        } else if (interfaceC4366d2 == C4372g.b.FACILITY_DETAIL_RESTAURANT) {
            hVar = h.RESTAURANT;
        } else {
            if (interfaceC4366d2 != C4372g.b.FACILITY_DETAIL_SHOP) {
                throw new IllegalStateException("Unexpected Calls: " + messageDetailActivity);
            }
            hVar = h.SHOP;
        }
        messageDetailActivity.startActivity(DetailActivity.Companion.b(DetailActivity.INSTANCE, messageDetailActivity, it.getId(), hVar, false, null, false, false, n.c.f51690b, 120, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(MessageDetailActivity messageDetailActivity, A8.b it) {
        C4448t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C4448t.a(errorTag, "error_tag_request_tps_token")) {
            M.H(messageDetailActivity, null, C5742s.h(it.getError(), messageDetailActivity, false, null, 6, null), null, 8, null);
        } else if (C4448t.a(errorTag, "error_tag_request_tps_base_url")) {
            String string = messageDetailActivity.getString(R$string.label_tps_base_url_error_message);
            C4448t.e(string, "getString(...)");
            M.H(messageDetailActivity, null, string, null, 8, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n S4(MessageDetailActivity messageDetailActivity) {
        Object serializableExtra;
        Intent intent = messageDetailActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public final U1 H4() {
        U1 u10 = this.actionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    @Override // H8.p0
    /* JADX INFO: renamed from: I4, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout U2() {
        O o10 = this.binding;
        if (o10 == null) {
            C4448t.w("binding");
            o10 = null;
        }
        ConstraintLayout container = o10.f52589x;
        C4448t.e(container, "container");
        return container;
    }

    public final p283v8.d J4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final MessageDetailScreenStore K4() {
        MessageDetailScreenStore messageDetailScreenStore = this.store;
        if (messageDetailScreenStore != null) {
            return messageDetailScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (O) f.g(this, R$layout.activity_message_detail);
        A0.B(K4().J(), this, new Ka.l() { // from class: x9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.M4(this.f60505a, (a.BrazeNewsEntry) obj);
            }
        });
        A0.z(K4().L(), this, new Ka.l() { // from class: x9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.N4(this.f60506a, (String) obj);
            }
        });
        A0.z(K4().K(), this, new Ka.l() { // from class: x9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.O4(this.f60507a, (String) obj);
            }
        });
        A0.z(K4().I(), this, new Ka.l() { // from class: x9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.P4(this.f60508a, (String) obj);
            }
        });
        A0.z(K4().H(), this, new Ka.l() { // from class: x9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.Q4(this.f60509a, (M7.a) obj);
            }
        });
        A0.z(K4().a(), this, new Ka.l() { // from class: x9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.R4(this.f60510a, (b) obj);
            }
        });
        O o10 = this.binding;
        if (o10 == null) {
            C4448t.w("binding");
            o10 = null;
        }
        OlcToolbar toolbar = o10.f52587D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        String stringExtra = getIntent().getStringExtra("key_message_detail_id");
        if (stringExtra != null) {
            p283v8.d.c(J4(), new ActionCreate[]{H4().e(stringExtra)}, null, null, 6, null);
        }
        U.x1(W2(), "Salesforce_Notice_Detail", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.MESSAGE_DETAIL);
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.c(this);
        }
    }
}
