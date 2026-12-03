package T6;

import S6.Library;
import S6.License;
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
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import za.G;

/* JADX INFO: compiled from: SimpleLibraryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"LT6/p;", "LX6/a;", "LT6/p$a;", "LS6/a;", "library", "LQ6/d;", "libsBuilder", "<init>", "(LS6/a;LQ6/d;)V", "Landroid/content/Context;", "ctx", "Lza/G;", "s", "(Landroid/content/Context;LQ6/d;LS6/a;)V", "holder", "", "", "payloads", "o", "(LT6/p$a;Ljava/util/List;)V", "Landroid/view/View;", "v", "r", "(Landroid/view/View;)LT6/p$a;", "f", "LS6/a;", "q", "()LS6/a;", "g", "LQ6/d;", "", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class p extends X6.a<a> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Library library;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Q6.d libsBuilder;

    /* JADX INFO: compiled from: SimpleLibraryItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LT6/p$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "setLibraryName$aboutlibraries", "(Landroid/widget/TextView;)V", "libraryName", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private TextView libraryName;

        /* JADX INFO: renamed from: T6.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SimpleLibraryItem.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/TypedArray;", "it", "Lza/G;", "<anonymous>", "(Landroid/content/res/TypedArray;)V"}, k = 3, mv = {1, 5, 1})
        static final class C0037a extends v implements Ka.l<TypedArray, G> {
            C0037a() {
                super(1);
            }

            public final void a(TypedArray typedArray) {
                t.f(typedArray, "it");
                a.this.getLibraryName().setTextColor(typedArray.getColorStateList(R$styleable.AboutLibraries_aboutLibrariesOpenSourceTitle));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((TypedArray) obj);
                return G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            t.f(view, "itemView");
            this.libraryName = (TextView) view;
            Context context = view.getContext();
            t.e(context, "ctx");
            U6.f.p(context, null, 0, 0, new C0037a(), 7, null);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getLibraryName() {
            return this.libraryName;
        }
    }

    public p(Library library, Q6.d dVar) {
        t.f(library, "library");
        t.f(dVar, "libsBuilder");
        this.library = library;
        this.libsBuilder = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(p pVar, Context context, View view) {
        t.f(pVar, "this$0");
        Q6.e.a.e();
        t.e(context, "ctx");
        pVar.s(context, pVar.libsBuilder, pVar.getLibrary());
    }

    private final void s(Context ctx, Q6.d libsBuilder, Library library) {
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

    @Override // V6.l
    public int getType() {
        return R$id.library_simple_item_id;
    }

    @Override // X6.a
    public int l() {
        return R$layout.listitem_minimal_opensource;
    }

    @Override // X6.b, V6.l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(a holder, List<? extends Object> payloads) {
        License licenseP;
        String licenseWebsite;
        t.f(holder, "holder");
        t.f(payloads, "payloads");
        super.h(holder, payloads);
        final Context context = ((RecyclerView.F) holder).itemView.getContext();
        holder.getLibraryName().setText(this.library.getLibraryName());
        if (this.library.p() != null && (((licenseP = this.library.p()) != null && (licenseWebsite = licenseP.getLicenseWebsite()) != null && licenseWebsite.length() > 0) || this.libsBuilder.getShowLicenseDialog())) {
            ((RecyclerView.F) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: T6.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p.p(this.a, context, view);
                }
            });
        }
        Q6.e.a.d();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Library getLibrary() {
        return this.library;
    }

    @Override // X6.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a m(View v) {
        t.f(v, "v");
        return new a(v);
    }
}
