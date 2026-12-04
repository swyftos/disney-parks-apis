package jp.tokyodisneyresort.portalapp.ui.news;

import B8.b;
import I8.q0;
import Ka.l;
import O7.y0;
import P9.j;
import T7.h;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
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
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1271b;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.u;
import p068wa.P0;
import p070x8.J1;
import p079za.G;
import x7.O;

/* JADX INFO: compiled from: MessageDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "J4", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Lx7/O;", "F", "Lx7/O;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "L4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MessageDetailScreenStore;)V", "store", "Lw8/d;", "H", "Lw8/d;", "K4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/J1;", "I", "Lx8/J1;", "I4", "()Lx8/J1;", "setActionCreator", "(Lx8/J1;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/utils/b;", "J", "Ljp/tokyodisneyresort/portalapp/utils/b;", "actionValue", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MessageDetailActivity extends q0 {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private O binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public MessageDetailScreenStore store;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public J1 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private InterfaceC1271b actionValue;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.MessageDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MessageDetailActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "newsId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "KEY_MESSAGE_DETAIL_ID", "Ljava/lang/String;", "ERROR_TAG_REQUEST_TPS_TOKEN", "ERROR_TAG_REQUEST_TPS_BASE_URL", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String newsId) {
            C1346t.f(context, "context");
            C1346t.f(newsId, "newsId");
            Intent intent = new Intent(context, (Class<?>) MessageDetailActivity.class);
            intent.putExtra("key_message_detail_id", newsId);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MessageDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: MessageDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements l<Intent, G> {
        c() {
        }

        public final void a(Intent intent) {
            C1346t.f(intent, "intent");
            MessageDetailActivity.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry b;
        final /* synthetic */ MessageDetailActivity c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry, MessageDetailActivity messageDetailActivity) {
            this.a = view;
            this.b = brazeNewsEntry;
            this.c = messageDetailActivity;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            InterfaceC1271b actionType;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry = this.b;
            if (brazeNewsEntry == null || (actionType = brazeNewsEntry.getActionType()) == null) {
                return;
            }
            if (actionType == C1277e.b.MESSAGE_DETAIL) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, this.c, this.b.getUrl(), false, n.c.b, 4, null));
                return;
            }
            if (actionType == C1277e.b.WEB_VIEW) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, this.c, this.b.getUrl(), null, 4, null));
                return;
            }
            if (actionType == C1277e.b.OPEN_BY_BROWSER) {
                if (this.b.getUrl() == null) {
                    return;
                }
                P0.a.m(this.c, this.b.getUrl(), this.c.new c());
                return;
            }
            if (actionType == C1277e.b.WEB_VIEW_FOR_RESERVATION) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.startActivity(Tvc2WebViewActivity.INSTANCE.d(this.c, this.b.getUrl(), y0.b));
                return;
            }
            if (actionType == C1277e.b.WEB_VIEW_DETAIL_TPS) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.K4().b(new ActionCreate[]{this.c.I4().h()}, u.FULL_SCREEN, "error_tag_request_tps_token");
                return;
            }
            if (actionType == C1277e.b.FACILITY_DETAIL_ATTRACTION) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.b)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.FACILITY_DETAIL_ENTERTAINMENT) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.c)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.FACILITY_DETAIL_GREETING) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.d)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.FACILITY_DETAIL_RESTAURANT) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.e)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.FACILITY_DETAIL_SHOP) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.f)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.WEB_VIEW_FACILITY_RESTAURANT) {
                if (this.b.getUrl() == null) {
                    return;
                }
                this.c.actionValue = actionType;
                p066w8.d.c(this.c.K4(), new ActionCreate[]{this.c.I4().d(this.b.getUrl(), h.e)}, null, null, 6, null);
                return;
            }
            if (actionType == C1277e.b.PHOTO_LIST) {
                androidx.appcompat.app.c cVar = this.c;
                cVar.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, cVar, j.MY_PHOTO, false, null, n.c.b, 12, null));
            } else if (actionType == C1277e.b.BRAZE_CONTENT_CARDS) {
                this.c.startActivity(new Intent((Context) this.c, (Class<?>) BrazeContentCardsActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G M4(MessageDetailActivity messageDetailActivity, a.BrazeNewsEntry brazeNewsEntry) {
        String strA;
        O o;
        boolean z;
        Date startAt;
        O o2 = messageDetailActivity.binding;
        O o3 = null;
        if (o2 == null) {
            C1346t.w("binding");
            o2 = null;
        }
        TextView title = o2.C;
        C1346t.e(title, "title");
        d1.j(title, brazeNewsEntry != null ? brazeNewsEntry.getTitle() : null);
        O o4 = messageDetailActivity.binding;
        if (o4 == null) {
            C1346t.w("binding");
            o4 = null;
        }
        TextView startAtTextView = o4.B;
        C1346t.e(startAtTextView, "startAtTextView");
        if (brazeNewsEntry == null || (startAt = brazeNewsEntry.getStartAt()) == null) {
            strA = null;
        } else {
            String string = messageDetailActivity.getString(R.string.label_date_format_1);
            C1346t.e(string, "getString(...)");
            strA = M.a(startAt, string);
        }
        d1.j(startAtTextView, strA);
        O o5 = messageDetailActivity.binding;
        if (o5 == null) {
            C1346t.w("binding");
            o5 = null;
        }
        TextView detailsTextView = o5.z;
        C1346t.e(detailsTextView, "detailsTextView");
        d1.j(detailsTextView, brazeNewsEntry != null ? brazeNewsEntry.getDetail() : null);
        if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == C1277e.b.PHOTO_LIST) {
            o = messageDetailActivity.binding;
            if (o == null) {
                C1346t.w("binding");
                o = null;
            }
            Button detailStepButton = o.y;
            C1346t.e(detailStepButton, "detailStepButton");
            detailStepButton.setVisibility(0);
        } else {
            if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == C1277e.b.BRAZE_CONTENT_CARDS) {
                o = messageDetailActivity.binding;
                if (o == null) {
                    C1346t.w("binding");
                    o = null;
                }
                Button detailStepButton2 = o.y;
                C1346t.e(detailStepButton2, "detailStepButton");
                detailStepButton2.setVisibility(0);
            } else {
                O o6 = messageDetailActivity.binding;
                if (o6 == null) {
                    C1346t.w("binding");
                    o6 = null;
                }
                Button detailStepButton3 = o6.y;
                C1346t.e(detailStepButton3, "detailStepButton");
                String url = brazeNewsEntry != null ? brazeNewsEntry.getUrl() : null;
                if (url == null || url.length() == 0) {
                    z = true;
                } else {
                    if ((brazeNewsEntry != null ? brazeNewsEntry.getActionType() : null) == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                detailStepButton3.setVisibility(z ? 8 : 0);
            }
        }
        O o7 = messageDetailActivity.binding;
        if (o7 == null) {
            C1346t.w("binding");
        } else {
            o3 = o7;
        }
        Button detailStepButton4 = o3.y;
        C1346t.e(detailStepButton4, "detailStepButton");
        detailStepButton4.setOnClickListener(new d(detailStepButton4, brazeNewsEntry, messageDetailActivity));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(MessageDetailActivity messageDetailActivity, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(messageDetailActivity.K4(), new ActionCreate[]{messageDetailActivity.I4().g()}, null, "error_tag_request_tps_base_url", 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G O4(MessageDetailActivity messageDetailActivity, String it) {
        C1346t.f(it, "it");
        TpsWebViewActivity.Companion companion = TpsWebViewActivity.INSTANCE;
        String str = (String) messageDetailActivity.L4().L().e();
        a.BrazeNewsEntry brazeNewsEntry = (a.BrazeNewsEntry) messageDetailActivity.L4().J().e();
        messageDetailActivity.startActivity(companion.b(messageDetailActivity, str, brazeNewsEntry != null ? brazeNewsEntry.getUrl() : null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P4(MessageDetailActivity messageDetailActivity, String it) {
        C1346t.f(it, "it");
        messageDetailActivity.startActivity(BrazeWebViewActivity.Companion.b(BrazeWebViewActivity.INSTANCE, messageDetailActivity, it, null, 4, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q4(MessageDetailActivity messageDetailActivity, P7.a it) {
        h hVar;
        C1346t.f(it, "it");
        InterfaceC1271b interfaceC1271b = messageDetailActivity.actionValue;
        InterfaceC1271b interfaceC1271b2 = null;
        if (interfaceC1271b == null) {
            C1346t.w("actionValue");
            interfaceC1271b = null;
        }
        if (interfaceC1271b == C1277e.b.WEB_VIEW_FACILITY_RESTAURANT) {
            p066w8.d.c(messageDetailActivity.K4(), new ActionCreate[]{messageDetailActivity.I4().f(it.a4())}, null, null, 6, null);
            return G.a;
        }
        InterfaceC1271b interfaceC1271b3 = messageDetailActivity.actionValue;
        if (interfaceC1271b3 == null) {
            C1346t.w("actionValue");
        } else {
            interfaceC1271b2 = interfaceC1271b3;
        }
        if (interfaceC1271b2 == C1277e.b.FACILITY_DETAIL_ATTRACTION) {
            hVar = h.b;
        } else if (interfaceC1271b2 == C1277e.b.FACILITY_DETAIL_ENTERTAINMENT) {
            hVar = h.c;
        } else if (interfaceC1271b2 == C1277e.b.FACILITY_DETAIL_GREETING) {
            hVar = h.d;
        } else if (interfaceC1271b2 == C1277e.b.FACILITY_DETAIL_RESTAURANT) {
            hVar = h.e;
        } else {
            if (interfaceC1271b2 != C1277e.b.FACILITY_DETAIL_SHOP) {
                throw new IllegalStateException("Unexpected Calls: " + messageDetailActivity);
            }
            hVar = h.f;
        }
        messageDetailActivity.startActivity(DetailActivity.Companion.b(DetailActivity.INSTANCE, messageDetailActivity, it.getId(), hVar, false, null, false, false, n.c.b, 120, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G R4(MessageDetailActivity messageDetailActivity, B8.b it) {
        C1346t.f(it, "it");
        String errorTag = it.getErrorTag();
        if (C1346t.a(errorTag, "error_tag_request_tps_token")) {
            K.H(messageDetailActivity, null, C1946s.h(it.getError(), messageDetailActivity, false, null, 6, null), null, 8, null);
        } else if (C1346t.a(errorTag, "error_tag_request_tps_base_url")) {
            String string = messageDetailActivity.getString(R.string.label_tps_base_url_error_message);
            C1346t.e(string, "getString(...)");
            K.H(messageDetailActivity, null, string, null, 8, null);
        }
        return G.a;
    }

    public final J1 I4() {
        J1 j1 = this.actionCreator;
        if (j1 != null) {
            return j1;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // I8.q0
    /* JADX INFO: renamed from: J4, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout V2() {
        O o = this.binding;
        if (o == null) {
            C1346t.w("binding");
            o = null;
        }
        ConstraintLayout container = o.x;
        C1346t.e(container, "container");
        return container;
    }

    public final p066w8.d K4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final MessageDetailScreenStore L4() {
        MessageDetailScreenStore messageDetailScreenStore = this.store;
        if (messageDetailScreenStore != null) {
            return messageDetailScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_message_detail);
        C1960z0.B(L4().J(), this, new l() { // from class: y9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.M4(this.a, (a.BrazeNewsEntry) obj);
            }
        });
        C1960z0.z(L4().L(), this, new l() { // from class: y9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.N4(this.a, (String) obj);
            }
        });
        C1960z0.z(L4().K(), this, new l() { // from class: y9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.O4(this.a, (String) obj);
            }
        });
        C1960z0.z(L4().I(), this, new l() { // from class: y9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.P4(this.a, (String) obj);
            }
        });
        C1960z0.z(L4().H(), this, new l() { // from class: y9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.Q4(this.a, (P7.a) obj);
            }
        });
        C1960z0.z(L4().a(), this, new l() { // from class: y9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageDetailActivity.R4(this.a, (b) obj);
            }
        });
        O o = this.binding;
        if (o == null) {
            C1346t.w("binding");
            o = null;
        }
        OlcToolbar toolbar = o.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        String stringExtra = getIntent().getStringExtra("key_message_detail_id");
        if (stringExtra != null) {
            p066w8.d.c(K4(), new ActionCreate[]{I4().e(stringExtra)}, null, null, 6, null);
        }
        X2().w1("Salesforce_Notice_Detail");
        w7.d.a.k(this, w7.b.I0);
    }
}
