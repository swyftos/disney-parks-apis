package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/HkdlJamLimitReachedConflictFallback;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "content", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", "getContent", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HkdlJamLimitReachedConflictFallback {

    @NotNull
    public static final HkdlJamLimitReachedConflictFallback INSTANCE = new HkdlJamLimitReachedConflictFallback();

    @NotNull
    private static final DasJamScreenContent.JamConflictTypeDetailsContent content = new DasJamScreenContent.JamConflictTypeDetailsContent(new TextWithAccessibility("DAS Return Time Limit Reached", _UrlKt.FRAGMENT_ENCODE_SET), new TextWithAccessibility("One or more Guests in your party has reached the maximum number of return time selections allowed at one time. You must redeem or cancel the active selection before choosing another. You can only have one active DAS return time at one time.", _UrlKt.FRAGMENT_ENCODE_SET), CollectionsKt.emptyList());
    public static final int $stable = 8;

    private HkdlJamLimitReachedConflictFallback() {
    }

    @NotNull
    public final DasJamScreenContent.JamConflictTypeDetailsContent getContent() {
        return content;
    }
}
