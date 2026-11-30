package com.disney.wdpro.facilityui.search;

import com.google.android.gms.actions.SearchIntents;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0001(B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0014J\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0014J%\u0010 \u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u001dJ\u0015\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/search/h;", "", "Lcom/disney/wdpro/analytics/k;", "helper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "action", SearchIntents.EXTRA_QUERY, "", "resultCount", "", "l", "(Ljava/lang/String;Ljava/lang/String;I)V", "searchType", "", "resultList", "e", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "h", "(Ljava/lang/String;I)V", "i", "(Ljava/lang/String;)V", "searchText", "position", "f", "(Ljava/lang/String;ILjava/lang/String;I)V", "g", "j", "()V", "c", "resultPosition", "d", "(Ljava/lang/String;II)V", "k", "type", "", "b", "(I)Z", "screenVariantValue", "a", "(I)V", "Lcom/disney/wdpro/analytics/k;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {

    @NotNull
    public static final String BUTTON_ITEM_SEARCH = "TypedSearchOffered";

    @NotNull
    private static final String KEYBOARD = "Keyboard";

    @NotNull
    public static final String KEYBOARD_HARDWARE_BACK_BUTTON = "deviceSearchBackButton";

    @NotNull
    public static final String KEYBOARD_SEARCH = "TypedSearchKeyboard";

    @NotNull
    private static final String KEYWORD = "search.keyword";

    @NotNull
    private static final String LINK_CATEGORY = "link.category";

    @NotNull
    private static final String LIST_NAME = "s.list1";

    @NotNull
    public static final String RESULTS_STATE = "content/finder/search/results";

    @NotNull
    private static final String RESULT_COUNT = "search.results.number";

    @NotNull
    private static final String RESULT_POSITION = "search.results.placement";

    @NotNull
    public static final String SAYT_SEARCH = "TypedSearchRecommended";

    @NotNull
    private static final String SCREEN_VARIANT = "screen.variant";

    @NotNull
    public static final String SEARCH = "Search";

    @NotNull
    public static final String SEARCH_PAGE_STATE = "content/finder/search";

    @NotNull
    private static final String SEARCH_TYPE = "search.type";

    @NotNull
    private static final String SEARCH_TYPED = "search.typed";

    @NotNull
    public static final String SELECTED_ACTION = "SelectSearchResult";

    @NotNull
    public static final String SUGGESTED_SEARCH = "SuggestedSearch";

    @NotNull
    private static final String VOICE_INPUT = "VoiceInput";

    @NotNull
    private final com.disney.wdpro.analytics.k helper;

    @Inject
    public h(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "helper");
        this.helper = kVar;
    }

    private final void l(String action, String query, int resultCount) {
        com.disney.wdpro.analytics.k kVar = this.helper;
        Pair pair = TuplesKt.to("link.category", SEARCH);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.b(action, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(KEYWORD, lowerCase), TuplesKt.to(RESULT_COUNT, String.valueOf(resultCount))}));
    }

    public final void a(int screenVariantValue) {
        this.helper.j("screen.variant", String.valueOf(screenVariantValue));
    }

    public final boolean b(int type) {
        return type == 15 || type == 4 || type == 3;
    }

    public final void c(@NotNull String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        com.disney.wdpro.analytics.k kVar = this.helper;
        String simpleName = d0.class.getSimpleName();
        Pair pair = TuplesKt.to(RESULT_COUNT, String.valueOf(resultCount));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.d(RESULTS_STATE, simpleName, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(KEYWORD, lowerCase)}));
    }

    public final void d(@NotNull String query, int resultPosition, int resultCount) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        com.disney.wdpro.analytics.k kVar = this.helper;
        Pair pair = TuplesKt.to("link.category", SEARCH);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.b(SELECTED_ACTION, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(KEYWORD, lowerCase), TuplesKt.to(RESULT_POSITION, String.valueOf(resultPosition)), TuplesKt.to(RESULT_COUNT, String.valueOf(resultCount))}));
    }

    public final void e(@NotNull String searchType, @NotNull String query, int resultCount, @NotNull List<String> resultList) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        com.disney.wdpro.analytics.k kVar = this.helper;
        String simpleName = d0.class.getSimpleName();
        Pair pair = TuplesKt.to(SEARCH_TYPE, searchType);
        Pair pair2 = TuplesKt.to(RESULT_COUNT, String.valueOf(resultCount));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.d(SEARCH_PAGE_STATE, simpleName, MapsKt.hashMapOf(new Pair[]{pair, pair2, TuplesKt.to(KEYWORD, lowerCase), TuplesKt.to(LIST_NAME, CollectionsKt.joinToString$default(resultList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null))}));
    }

    public final void f(@NotNull String query, int resultCount, @NotNull String searchText, int position) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        com.disney.wdpro.analytics.k kVar = this.helper;
        Pair pair = TuplesKt.to("link.category", SEARCH);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = searchText.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.b(SAYT_SEARCH, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(KEYWORD, lowerCase), TuplesKt.to(RESULT_COUNT, String.valueOf(resultCount)), TuplesKt.to(RESULT_POSITION, String.valueOf(position + 1)), TuplesKt.to(SEARCH_TYPED, query)}));
    }

    public final void g(@NotNull String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        l(BUTTON_ITEM_SEARCH, query, resultCount);
    }

    public final void h(@NotNull String query, int resultCount) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        l(KEYBOARD_SEARCH, query, resultCount);
    }

    public final void i(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        com.disney.wdpro.analytics.k kVar = this.helper;
        Pair pair = TuplesKt.to("link.category", SEARCH);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = query.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        kVar.b(SUGGESTED_SEARCH, MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(KEYWORD, lowerCase)}));
    }

    public final void j() {
        this.helper.b(KEYBOARD_HARDWARE_BACK_BUTTON, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", SEARCH)}));
    }

    public final void k() {
        this.helper.b(VOICE_INPUT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", KEYBOARD)}));
    }
}
