package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasSummaryStripper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "TAG_REGEX", "Lkotlin/text/Regex;", "ENTITY_REPLACEMENTS", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/Pair;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "strip", "html", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasSummaryStripper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasSummaryStripper.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasSummaryStripper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1869#2,2:36\n1#3:38\n*S KotlinDebug\n*F\n+ 1 DasSummaryStripper.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DasSummaryStripper\n*L\n31#1:36,2\n*E\n"})
public final class DasSummaryStripper {

    @NotNull
    public static final DasSummaryStripper INSTANCE = new DasSummaryStripper();

    @NotNull
    private static final Regex TAG_REGEX = new Regex("<[^>]*>");

    @NotNull
    private static final List<Pair<String, String>> ENTITY_REPLACEMENTS = CollectionsKt.listOf(new Pair[]{TuplesKt.to("&nbsp;", " "), TuplesKt.to("&amp;", "&"), TuplesKt.to("&lt;", "<"), TuplesKt.to("&gt;", ">"), TuplesKt.to("&quot;", "\""), TuplesKt.to("&#39;", "'"), TuplesKt.to("&apos;", "'")});

    private DasSummaryStripper() {
    }

    @Nullable
    public final String strip(@Nullable String html) {
        if (html == null || StringsKt.isBlank(html)) {
            return null;
        }
        String strReplace = TAG_REGEX.replace(html, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
        Iterator<T> it = ENTITY_REPLACEMENTS.iterator();
        String strReplace$default = strReplace;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            strReplace$default = StringsKt.replace$default(strReplace$default, (String) pair.component1(), (String) pair.component2(), false, 4, (Object) null);
        }
        String string = StringsKt.trim(strReplace$default).toString();
        if (StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }
}
