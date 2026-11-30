package com.disney.wdpro.share_lib.entity;

import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/share_lib/entity/ShareChannelCode;", "", "code", "", "trackCtaValue", "myPlanChannelType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getTrackCtaValue", "getMyPlanChannelType", "QQ", "QZone", "Weibo", "Wechat", "WeChatMoments", "Save", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ShareChannelCode {
    QQ("QQ_Chat", "qq_chat", "SHDRShareTypeQQMessage"),
    QZone("QQ_Zone", "qqzone", "SHDRShareTypeQzone"),
    Weibo("Weibo", "weibo", "SHDRShareTypeSinaWeibo"),
    Wechat("Wechat_Chat", HarmonyAnalyticsValue.CTA_SHARE_WECHAT_CHAT, "SHDRShareTypeWechatSession"),
    WeChatMoments("Wechat_Moments", "wechat_moments", "SHDRShareTypeWechatTimeLine"),
    Save("Poster_Save", "poster", "");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String code;
    private final String myPlanChannelType;
    private final String trackCtaValue;

    ShareChannelCode(String str, String str2, String str3) {
        this.code = str;
        this.trackCtaValue = str2;
        this.myPlanChannelType = str3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMyPlanChannelType() {
        return this.myPlanChannelType;
    }

    public final String getTrackCtaValue() {
        return this.trackCtaValue;
    }
}
