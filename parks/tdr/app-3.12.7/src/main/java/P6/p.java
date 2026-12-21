package P6;

import O6.Library;
import O6.License;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import com.mikepenz.aboutlibraries.R$styleable;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: SimpleLibraryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"LP6/p;", "LT6/a;", "LP6/p$a;", "LO6/a;", "library", "LM6/d;", "libsBuilder", "<init>", "(LO6/a;LM6/d;)V", "Landroid/content/Context;", "ctx", "Lza/G;", "s", "(Landroid/content/Context;LM6/d;LO6/a;)V", "holder", "", "", "payloads", "o", "(LP6/p$a;Ljava/util/List;)V", "Landroid/view/View;", "v", "r", "(Landroid/view/View;)LP6/p$a;", "f", "LO6/a;", "q", "()LO6/a;", "g", "LM6/d;", "", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class p extends T6.a<a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Library library;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final M6.d libsBuilder;

    /* JADX INFO: compiled from: SimpleLibraryItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LP6/p$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "setLibraryName$aboutlibraries", "(Landroid/widget/TextView;)V", "libraryName", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private TextView libraryName;

        /* JADX INFO: renamed from: P6.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SimpleLibraryItem.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/TypedArray;", "it", "Lza/G;", "<anonymous>", "(Landroid/content/res/TypedArray;)V"}, k = 3, mv = {1, 5, 1})
        static final class C0103a extends AbstractC4450v implements Ka.l<TypedArray, G> {
            C0103a() {
                super(1);
            }

            public final void a(TypedArray it) {
                C4448t.f(it, "it");
                a.this.getLibraryName().setTextColor(it.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceTitle));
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
            this.libraryName = (TextView) itemView;
            Context ctx = itemView.getContext();
            C4448t.e(ctx, "ctx");
            Q6.f.p(ctx, null, 0, 0, new C0103a(), 7, null);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getLibraryName() {
            return this.libraryName;
        }
    }

    public p(Library library, M6.d libsBuilder) {
        C4448t.f(library, "library");
        C4448t.f(libsBuilder, "libsBuilder");
        this.library = library;
        this.libsBuilder = libsBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(p this$0, Context ctx, View view) {
        C4448t.f(this$0, "this$0");
        M6.e.f8809a.e();
        C4448t.e(ctx, "ctx");
        this$0.s(ctx, this$0.libsBuilder, this$0.getLibrary());
    }

    private final void s(Context ctx, M6.d libsBuilder, Library library) {
        License licenseP;
        String licenseDescription;
        try {
            boolean showLicenseDialog = libsBuilder.getShowLicenseDialog();
            String licenseWebsite = null;
            if (showLicenseDialog && (licenseP = library.p()) != null && (licenseDescription = licenseP.getLicenseDescription()) != null && licenseDescription.length() > 0) {
                androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(ctx);
                License licenseP2 = library.p();
                if (licenseP2 != null) {
                    licenseWebsite = licenseP2.getLicenseDescription();
                }
                aVar.d(Html.fromHtml(licenseWebsite));
                aVar.create().show();
                return;
            }
            License licenseP3 = library.p();
            if (licenseP3 != null) {
                licenseWebsite = licenseP3.getLicenseWebsite();
            }
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(licenseWebsite)));
        } catch (Exception unused) {
        }
    }

    @Override // R6.l
    public int getType() {
        return R$id.library_simple_item_id;
    }

    @Override // T6.a
    public int l() {
        return R$layout.listitem_minimal_opensource;
    }

    @Override // T6.b, R6.l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(a holder, List<? extends Object> payloads) {
        License licenseP;
        String licenseWebsite;
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        super.h(holder, payloads);
        final Context context = holder.itemView.getContext();
        holder.getLibraryName().setText(this.library.getLibraryName());
        if (this.library.p() != null && (((licenseP = this.library.p()) != null && (licenseWebsite = licenseP.getLicenseWebsite()) != null && licenseWebsite.length() > 0) || this.libsBuilder.getShowLicenseDialog())) {
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: P6.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p.p(this.f9867a, context, view);
                }
            });
        }
        M6.e.f8809a.d();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Library getLibrary() {
        return this.library;
    }

    @Override // T6.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a m(View v10) {
        C4448t.f(v10, "v");
        return new a(v10);
    }
}
