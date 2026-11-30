package com.disney.wdpro.ticketcommerce.mvp.utils;

import android.text.TextUtils;
import com.disney.wdpro.ticketcommerce.mvp.models.BlockoutDate;

/* JADX INFO: loaded from: classes28.dex */
public final class BlockoutDateUtilities {
    private BlockoutDateUtilities() {
    }

    public static boolean isBackOfBrickLinkEnabled(BlockoutDate blockoutDate) {
        return (TextUtils.isEmpty(blockoutDate.getLink()) || TextUtils.isEmpty(blockoutDate.getLinkText()) || TextUtils.isEmpty(blockoutDate.getBackOfBrickBody()) || !blockoutDate.getBackOfBrickBody().contains(BlockoutDate.LINK_TEXT_TOKEN)) ? false : true;
    }

    public static boolean isLinkApplyEnabled(BlockoutDate blockoutDate) {
        return !TextUtils.isEmpty(blockoutDate.getDescription());
    }
}
