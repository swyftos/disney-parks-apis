package eu;

import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0001(B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0014J\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0014J%\u0010 \u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u001dJ\u0015\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*¨\u0006,"}, d2 = {"Leu/h;", "", "Lqm/j;", "helper", "<init>", "(Lqm/j;)V", "", "action", "query", "", "resultCount", "", "l", "(Ljava/lang/String;Ljava/lang/String;I)V", "searchType", "", "resultList", "e", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "h", "(Ljava/lang/String;I)V", "i", "(Ljava/lang/String;)V", "searchText", "position", "f", "(Ljava/lang/String;ILjava/lang/String;I)V", "g", "j", "()V", "c", "resultPosition", "d", "(Ljava/lang/String;II)V", "k", UXProxyConstants.FlowControl.TYPE_KEY, "", "b", "(I)Z", "screenVariantValue", "a", "(I)V", "Lqm/j;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    private final qm.j helper;

    @Inject
    public h(qm.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "helper");
        this.helper = jVar;
    }

    private final void l(String action, String query, int resultCount) {
        qm.j jVar = this.helper;
        Pair pair = TuplesKt.to("link.category", "Search");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.b(action, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to("search.keyword", lowerCase), TuplesKt.to("search.results.number", String.valueOf(resultCount))}));
    }

    public final void a(int screenVariantValue) {
        this.helper.h("screen.variant", String.valueOf(screenVariantValue));
    }

    public final boolean b(int type) {
        return type == 15 || type == 4 || type == 3;
    }

    public final void c(String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, "query");
        qm.j jVar = this.helper;
        String simpleName = d0.class.getSimpleName();
        Pair pair = TuplesKt.to("search.results.number", String.valueOf(resultCount));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.d("content/finder/search/results", simpleName, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to("search.keyword", lowerCase)}));
    }

    public final void d(String query, int resultPosition, int resultCount) {
        Intrinsics.checkNotNullParameter(query, "query");
        qm.j jVar = this.helper;
        Pair pair = TuplesKt.to("link.category", "Search");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.b("SelectSearchResult", MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to("search.keyword", lowerCase), TuplesKt.to("search.results.placement", String.valueOf(resultPosition)), TuplesKt.to("search.results.number", String.valueOf(resultCount))}));
    }

    public final void e(String searchType, String query, int resultCount, List<String> resultList) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        qm.j jVar = this.helper;
        String simpleName = d0.class.getSimpleName();
        Pair pair = TuplesKt.to("search.type", searchType);
        Pair pair2 = TuplesKt.to("search.results.number", String.valueOf(resultCount));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.d("content/finder/search", simpleName, MapsKt.hashMapOf(new Pair[]{pair, pair2, TuplesKt.to("search.keyword", lowerCase), TuplesKt.to("s.list1", CollectionsKt.joinToString$default(resultList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null))}));
    }

    public final void f(String query, int resultCount, String searchText, int position) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        qm.j jVar = this.helper;
        Pair pair = TuplesKt.to("link.category", "Search");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = searchText.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.b("TypedSearchRecommended", MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to("search.keyword", lowerCase), TuplesKt.to("search.results.number", String.valueOf(resultCount)), TuplesKt.to("search.results.placement", String.valueOf(position + 1)), TuplesKt.to("search.typed", query)}));
    }

    public final void g(String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, "query");
        l("TypedSearchOffered", query, resultCount);
    }

    public final void h(String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, "query");
        l("TypedSearchKeyboard", query, resultCount);
    }

    public final void i(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        qm.j jVar = this.helper;
        Pair pair = TuplesKt.to("link.category", "Search");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jVar.b("SuggestedSearch", MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to("search.keyword", lowerCase)}));
    }

    public final void j() {
        this.helper.b("deviceSearchBackButton", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "Search")}));
    }

    public final void k() {
        this.helper.b("VoiceInput", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "Keyboard")}));
    }
}
