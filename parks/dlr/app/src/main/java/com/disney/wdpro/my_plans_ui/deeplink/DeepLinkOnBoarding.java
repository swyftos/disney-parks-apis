package com.disney.wdpro.my_plans_ui.deeplink;

import com.disney.wdpro.commons.deeplink.c;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/deeplink/DeepLinkOnBoarding;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "PARTY_ONBOARDED", "PARTY_NOT_ONBOARDED", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DeepLinkOnBoarding implements c {
    PARTY_ONBOARDED { // from class: com.disney.wdpro.my_plans_ui.deeplink.DeepLinkOnBoarding.PARTY_ONBOARDED
        @Override // com.disney.wdpro.my_plans_ui.deeplink.DeepLinkOnBoarding
        @NotNull
        public String getLink() {
            return DeepLinkConstantsKt.child(DeepLinkOnBoarding.ROOT_MAGIC_ACCESS, "mygenieday?tab=day");
        }
    },
    PARTY_NOT_ONBOARDED { // from class: com.disney.wdpro.my_plans_ui.deeplink.DeepLinkOnBoarding.PARTY_NOT_ONBOARDED
        @Override // com.disney.wdpro.my_plans_ui.deeplink.DeepLinkOnBoarding
        @NotNull
        public String getLink() {
            return DeepLinkConstantsKt.child(DeepLinkOnBoarding.ROOT_MERLIN, "onboarding?version=2");
        }
    };


    @NotNull
    private static final String ROOT_MAGIC_ACCESS = "magicaccess";

    @NotNull
    private static final String ROOT_MERLIN = "merlin";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ DeepLinkOnBoarding(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<DeepLinkOnBoarding> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public abstract /* synthetic */ String getLink();
}
