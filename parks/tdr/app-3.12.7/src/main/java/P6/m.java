package P6;

import O6.Library;
import O6.License;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.aboutlibraries.R$attr;
import com.mikepenz.aboutlibraries.R$color;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import com.mikepenz.aboutlibraries.R$styleable;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: LibraryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&¨\u0006+"}, d2 = {"LP6/m;", "LT6/a;", "LP6/m$a;", "LO6/a;", "library", "LM6/d;", "libsBuilder", "<init>", "(LO6/a;LM6/d;)V", "Landroid/content/Context;", "ctx", "", "authorWebsite", "Lza/G;", "C", "(Landroid/content/Context;Ljava/lang/String;)V", "libraryWebsite", "D", "E", "(Landroid/content/Context;LM6/d;LO6/a;)V", "holder", "", "", "payloads", "t", "(LP6/m$a;Ljava/util/List;)V", "Landroid/view/View;", "v", "B", "(Landroid/view/View;)LP6/m$a;", "f", "LO6/a;", "A", "()LO6/a;", "g", "LM6/d;", "", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class m extends T6.a<a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Library library;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final M6.d libsBuilder;

    /* JADX INFO: compiled from: LibraryItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\"\u0010&\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0005R\"\u0010)\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\"\u0010,\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010$\"\u0004\b+\u0010\u0005R\"\u0010/\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\"\u00102\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001c¨\u00063"}, d2 = {"LP6/m$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/google/android/material/card/MaterialCardView;", "a", "Lcom/google/android/material/card/MaterialCardView;", "e", "()Lcom/google/android/material/card/MaterialCardView;", "setCard$aboutlibraries", "(Lcom/google/android/material/card/MaterialCardView;)V", "card", "Landroid/content/res/ColorStateList;", "b", "Landroid/content/res/ColorStateList;", "f", "()Landroid/content/res/ColorStateList;", "n", "(Landroid/content/res/ColorStateList;)V", "defaultRippleColor", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "setLibraryName$aboutlibraries", "(Landroid/widget/TextView;)V", "libraryName", "d", "h", "setLibraryCreator$aboutlibraries", "libraryCreator", "Landroid/view/View;", "j", "()Landroid/view/View;", "setLibraryDescriptionDivider$aboutlibraries", "libraryDescriptionDivider", "i", "setLibraryDescription$aboutlibraries", "libraryDescription", "g", "setLibraryBottomDivider$aboutlibraries", "libraryBottomDivider", "m", "setLibraryVersion$aboutlibraries", "libraryVersion", "k", "setLibraryLicense$aboutlibraries", "libraryLicense", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private MaterialCardView card;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ColorStateList defaultRippleColor;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private TextView libraryName;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private TextView libraryCreator;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private View libraryDescriptionDivider;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private TextView libraryDescription;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private View libraryBottomDivider;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private TextView libraryVersion;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private TextView libraryLicense;

        /* JADX INFO: renamed from: P6.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LibraryItem.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/TypedArray;", "it", "Lza/G;", "<anonymous>", "(Landroid/content/res/TypedArray;)V"}, k = 3, mv = {1, 5, 1})
        static final class C0102a extends AbstractC4450v implements Ka.l<TypedArray, G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f9866b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0102a(Context context) {
                super(1);
                this.f9866b = context;
            }

            public final void a(TypedArray it) {
                C4448t.f(it, "it");
                MaterialCardView card = a.this.getCard();
                int i10 = R$styleable.AboutLibraries_aboutLibrariesCardBackground;
                Context ctx = this.f9866b;
                C4448t.e(ctx, "ctx");
                int i11 = R$attr.aboutLibrariesCardBackground;
                Context ctx2 = this.f9866b;
                C4448t.e(ctx2, "ctx");
                card.setCardBackgroundColor(it.getColor(i10, Q6.f.l(ctx, i11, Q6.f.j(ctx2, R$color.about_libraries_card))));
                a aVar = a.this;
                aVar.n(aVar.getCard().getRippleColor());
                a.this.getLibraryName().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceTitle));
                a.this.getLibraryCreator().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                View libraryDescriptionDivider = a.this.getLibraryDescriptionDivider();
                int i12 = R$styleable.AboutLibraries_aboutLibrariesOpenSourceDivider;
                Context ctx3 = this.f9866b;
                C4448t.e(ctx3, "ctx");
                int i13 = R$attr.aboutLibrariesOpenSourceDivider;
                Context ctx4 = this.f9866b;
                C4448t.e(ctx4, "ctx");
                libraryDescriptionDivider.setBackgroundColor(it.getColor(i12, Q6.f.l(ctx3, i13, Q6.f.j(ctx4, R$color.about_libraries_dividerLight_openSource))));
                a.this.getLibraryDescription().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                View libraryBottomDivider = a.this.getLibraryBottomDivider();
                int i14 = R$styleable.AboutLibraries_aboutLibrariesOpenSourceDivider;
                Context ctx5 = this.f9866b;
                C4448t.e(ctx5, "ctx");
                int i15 = R$attr.aboutLibrariesOpenSourceDivider;
                Context ctx6 = this.f9866b;
                C4448t.e(ctx6, "ctx");
                libraryBottomDivider.setBackgroundColor(it.getColor(i14, Q6.f.l(ctx5, i15, Q6.f.j(ctx6, R$color.about_libraries_dividerLight_openSource))));
                a.this.getLibraryVersion().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
                a.this.getLibraryLicense().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceText));
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(TypedArray typedArray) {
                a(typedArray);
                return G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View itemView) {
            super(itemView);
            C4448t.f(itemView, "itemView");
            this.card = (MaterialCardView) itemView;
            View viewFindViewById = itemView.findViewById(R$id.libraryName);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.libraryCreator);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryCreator = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.libraryDescriptionDivider);
            C4448t.e(viewFindViewById3, "itemView.findViewById(R.…ibraryDescriptionDivider)");
            this.libraryDescriptionDivider = viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.libraryDescription);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryDescription = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.libraryBottomDivider);
            C4448t.e(viewFindViewById5, "itemView.findViewById(R.id.libraryBottomDivider)");
            this.libraryBottomDivider = viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.libraryVersion);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryVersion = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.libraryLicense);
            if (viewFindViewById7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.libraryLicense = (TextView) viewFindViewById7;
            Context ctx = itemView.getContext();
            C4448t.e(ctx, "ctx");
            Q6.f.p(ctx, null, 0, 0, new C0102a(ctx), 7, null);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final MaterialCardView getCard() {
            return this.card;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ColorStateList getDefaultRippleColor() {
            return this.defaultRippleColor;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final View getLibraryBottomDivider() {
            return this.libraryBottomDivider;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final TextView getLibraryCreator() {
            return this.libraryCreator;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final TextView getLibraryDescription() {
            return this.libraryDescription;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final View getLibraryDescriptionDivider() {
            return this.libraryDescriptionDivider;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final TextView getLibraryLicense() {
            return this.libraryLicense;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getLibraryName() {
            return this.libraryName;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getLibraryVersion() {
            return this.libraryVersion;
        }

        public final void n(ColorStateList colorStateList) {
            this.defaultRippleColor = colorStateList;
        }
    }

    public m(Library library, M6.d libsBuilder) {
        C4448t.f(library, "library");
        C4448t.f(libsBuilder, "libsBuilder");
        this.library = library;
        this.libsBuilder = libsBuilder;
    }

    private final void C(Context ctx, String authorWebsite) {
        try {
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(authorWebsite)));
        } catch (Exception unused) {
        }
    }

    private final void D(Context ctx, String libraryWebsite) {
        try {
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(libraryWebsite)));
        } catch (Exception unused) {
        }
    }

    private final void E(Context ctx, M6.d libsBuilder, Library library) {
        License licenseP;
        String licenseDescription;
        String licenseDescription2;
        try {
            if (libsBuilder.getShowLicenseDialog() && (licenseP = library.p()) != null && (licenseDescription = licenseP.getLicenseDescription()) != null && licenseDescription.length() > 0) {
                androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(ctx);
                License licenseP2 = library.p();
                String str = "";
                if (licenseP2 != null && (licenseDescription2 = licenseP2.getLicenseDescription()) != null) {
                    str = licenseDescription2;
                }
                aVar.d(p132k0.b.a(str, 0));
                aVar.create().show();
                return;
            }
            License licenseP3 = library.p();
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(licenseP3 == null ? null : licenseP3.getLicenseWebsite())));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        this$0.C(ctx, this$0.getLibrary().getAuthorWebsite());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        this$0.C(ctx, this$0.getLibrary().getAuthorWebsite());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        String libraryWebsite = this$0.getLibrary().getLibraryWebsite();
        if (libraryWebsite.length() <= 0) {
            libraryWebsite = null;
        }
        if (libraryWebsite == null) {
            libraryWebsite = this$0.getLibrary().getRepositoryLink();
        }
        this$0.D(ctx, libraryWebsite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        String libraryWebsite = this$0.getLibrary().getLibraryWebsite();
        if (libraryWebsite.length() <= 0) {
            libraryWebsite = null;
        }
        if (libraryWebsite == null) {
            libraryWebsite = this$0.getLibrary().getRepositoryLink();
        }
        this$0.D(ctx, libraryWebsite);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        this$0.E(ctx, this$0.libsBuilder, this$0.getLibrary());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(m this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        this$0.E(ctx, this$0.libsBuilder, this$0.getLibrary());
        return true;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Library getLibrary() {
        return this.library;
    }

    @Override // T6.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public a m(View v10) {
        C4448t.f(v10, "v");
        return new a(v10);
    }

    @Override // R6.l
    public int getType() {
        return R$id.library_item_id;
    }

    @Override // T6.a
    public int l() {
        return R$layout.listitem_opensource;
    }

    @Override // T6.b, R6.l
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void h(a holder, List<? extends Object> payloads) {
        License licenseP;
        String licenseName;
        License licenseP2;
        String licenseWebsite;
        License licenseP3;
        String licenseName2;
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        super.h(holder, payloads);
        final Context context = holder.itemView.getContext();
        holder.getLibraryName().setText(this.library.getLibraryName());
        holder.getLibraryCreator().setText(this.library.getAuthor());
        if (TextUtils.isEmpty(this.library.getLibraryDescription())) {
            holder.getLibraryDescription().setVisibility(8);
            holder.getLibraryDescriptionDivider().setVisibility(8);
        } else {
            holder.getLibraryDescription().setVisibility(0);
            holder.getLibraryDescriptionDivider().setVisibility(0);
            holder.getLibraryDescription().setText(p132k0.b.a(this.library.getLibraryDescription(), 0));
        }
        boolean z10 = this.libsBuilder.getShowVersion() || this.libsBuilder.getShowLicense();
        if ((this.library.getLibraryVersion().length() != 0 || (licenseP3 = this.library.p()) == null || (licenseName2 = licenseP3.getLicenseName()) == null || licenseName2.length() != 0) && z10) {
            holder.getLibraryBottomDivider().setVisibility(0);
            holder.getLibraryVersion().setVisibility(0);
            holder.getLibraryLicense().setVisibility(0);
            if (this.library.getLibraryVersion().length() <= 0 || !this.libsBuilder.getShowVersion()) {
                holder.getLibraryVersion().setText("");
            } else {
                holder.getLibraryVersion().setText(this.library.getLibraryVersion());
            }
            if (this.library.p() == null || (licenseP = this.library.p()) == null || (licenseName = licenseP.getLicenseName()) == null || licenseName.length() <= 0 || !this.libsBuilder.getShowLicense()) {
                holder.getLibraryLicense().setText("");
            } else {
                TextView libraryLicense = holder.getLibraryLicense();
                License licenseP4 = this.library.p();
                libraryLicense.setText(licenseP4 == null ? null : licenseP4.getLicenseName());
            }
        } else {
            holder.getLibraryBottomDivider().setVisibility(8);
            holder.getLibraryVersion().setVisibility(8);
            holder.getLibraryLicense().setVisibility(8);
        }
        if (this.library.getAuthorWebsite().length() > 0) {
            holder.getLibraryCreator().setClickable(true);
            holder.getLibraryCreator().setOnClickListener(new View.OnClickListener() { // from class: P6.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.u(this.f9842a, context, view);
                }
            });
            holder.getLibraryCreator().setOnLongClickListener(new View.OnLongClickListener() { // from class: P6.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.v(this.f9844a, context, view);
                }
            });
        } else {
            holder.getLibraryCreator().setClickable(false);
            holder.getLibraryCreator().setOnTouchListener(null);
            holder.getLibraryCreator().setOnClickListener(null);
            holder.getLibraryCreator().setOnLongClickListener(null);
        }
        if (this.library.getLibraryWebsite().length() <= 0 && this.library.getRepositoryLink().length() <= 0) {
            holder.getCard().setClickable(false);
            holder.getCard().setRippleColor(ColorStateList.valueOf(0));
            holder.getCard().setOnTouchListener(null);
            holder.getCard().setOnClickListener(null);
            holder.getCard().setOnLongClickListener(null);
        } else {
            holder.getCard().setClickable(true);
            holder.getCard().setRippleColor(holder.getDefaultRippleColor());
            holder.getCard().setOnClickListener(new View.OnClickListener() { // from class: P6.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.w(this.f9846a, context, view);
                }
            });
            holder.getCard().setOnLongClickListener(new View.OnLongClickListener() { // from class: P6.j
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.x(this.f9848a, context, view);
                }
            });
        }
        if (this.library.p() == null || (((licenseP2 = this.library.p()) == null || (licenseWebsite = licenseP2.getLicenseWebsite()) == null || licenseWebsite.length() <= 0) && !this.libsBuilder.getShowLicenseDialog())) {
            holder.getLibraryLicense().setClickable(false);
            holder.getLibraryLicense().setOnTouchListener(null);
            holder.getLibraryLicense().setOnClickListener(null);
            holder.getLibraryLicense().setOnLongClickListener(null);
        } else {
            holder.getLibraryLicense().setClickable(true);
            holder.getLibraryLicense().setOnClickListener(new View.OnClickListener() { // from class: P6.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.y(this.f9850a, context, view);
                }
            });
            holder.getLibraryLicense().setOnLongClickListener(new View.OnLongClickListener() { // from class: P6.l
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m.z(this.f9852a, context, view);
                }
            });
        }
        M6.e.f8809a.d();
    }
}
