package com.disney.wdpro.ticketsandpasses.linking.ext;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"addWhiteSpaceBetweenChar", "", "tickets-and-passes-linking_release"}, k = TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nStringExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtension.kt\ncom/disney/wdpro/ticketsandpasses/linking/ext/StringExtensionKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,11:1\n1179#2,2:12\n*S KotlinDebug\n*F\n+ 1 StringExtension.kt\ncom/disney/wdpro/ticketsandpasses/linking/ext/StringExtensionKt\n*L\n9#1:12,2\n*E\n"})
public final class StringExtensionKt {
    @NotNull
    public static final String addWhiteSpaceBetweenChar(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            sb.append(TicketsAndPassesConstants.SINGLE_SPACE);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
