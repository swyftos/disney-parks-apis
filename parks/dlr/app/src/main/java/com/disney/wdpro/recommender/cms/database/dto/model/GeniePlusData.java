package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\b\u009c\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 ê\u00012\u00020\u0001:\u0002ê\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\tR\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\u001a\u0010$\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR*\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R\u001a\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\"\u0010@\u001a\n\u0012\u0004\u0012\u00020A\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010:\"\u0004\bC\u0010<R\u001a\u0010D\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0007\"\u0004\bF\u0010\tR\u001a\u0010G\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR\u001a\u0010J\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\tR\u001a\u0010M\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0007\"\u0004\bO\u0010\tR\u001a\u0010P\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0007\"\u0004\bR\u0010\tR\u001a\u0010S\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\tR\u001a\u0010V\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0007\"\u0004\bX\u0010\tR\u001a\u0010Y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\tR\u001a\u0010\\\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\tR\u001a\u0010_\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0007\"\u0004\ba\u0010\tR\u001a\u0010b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\tR\u001a\u0010e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001a\u0010k\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001a\u0010n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001a\u0010q\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001a\u0010t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001a\u0010w\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001a\u0010z\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR\u001a\u0010}\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0007\"\u0004\b\u007f\u0010\tR\u001d\u0010\u0080\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007\"\u0005\b\u0082\u0001\u0010\tR\u001d\u0010\u0083\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007\"\u0005\b\u0085\u0001\u0010\tR-\u0010\u0086\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u000f\"\u0005\b\u0088\u0001\u0010\u0011R\u001d\u0010\u0089\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\tR\u001d\u0010\u008c\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\tR\u001d\u0010\u008f\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\tR\u001d\u0010\u0092\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\tR-\u0010\u0095\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u000f\"\u0005\b\u0097\u0001\u0010\u0011R\u001d\u0010\u0098\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\tR\u001d\u0010\u009b\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0007\"\u0005\b\u009d\u0001\u0010\tR-\u0010\u009e\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u000f\"\u0005\b \u0001\u0010\u0011R\u001d\u0010¡\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010\u0007\"\u0005\b£\u0001\u0010\tR\u001d\u0010¤\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0007\"\u0005\b¦\u0001\u0010\tR\u001d\u0010§\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u0007\"\u0005\b©\u0001\u0010\tR\u001d\u0010ª\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u0007\"\u0005\b¬\u0001\u0010\tR\u001d\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u0007\"\u0005\b¯\u0001\u0010\tR\u001d\u0010°\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010\u0007\"\u0005\b²\u0001\u0010\tR\u001d\u0010³\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0001\u0010\u0007\"\u0005\bµ\u0001\u0010\tR\u001d\u0010¶\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b·\u0001\u0010\u0007\"\u0005\b¸\u0001\u0010\tR\u001d\u0010¹\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bº\u0001\u0010\u0007\"\u0005\b»\u0001\u0010\tR\u001d\u0010¼\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b½\u0001\u0010\u0007\"\u0005\b¾\u0001\u0010\tR\u001d\u0010¿\u0001\u001a\u00020\u0019X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÀ\u0001\u0010\u001b\"\u0005\bÁ\u0001\u0010\u001dR\u001d\u0010Â\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÃ\u0001\u0010\u0007\"\u0005\bÄ\u0001\u0010\tR\u001d\u0010Å\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0001\u0010\u0007\"\u0005\bÇ\u0001\u0010\tR\u001d\u0010È\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÉ\u0001\u0010\u0007\"\u0005\bÊ\u0001\u0010\tR\u001d\u0010Ë\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0001\u0010\u0007\"\u0005\bÍ\u0001\u0010\tR\u001d\u0010Î\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0007\"\u0005\bÐ\u0001\u0010\tR\u001d\u0010Ñ\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010\u0007\"\u0005\bÓ\u0001\u0010\tR\u001d\u0010Ô\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÕ\u0001\u0010\u0007\"\u0005\bÖ\u0001\u0010\tR\u001d\u0010×\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010\u0007\"\u0005\bÙ\u0001\u0010\tR\u001d\u0010Ú\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÛ\u0001\u0010\u0007\"\u0005\bÜ\u0001\u0010\tR$\u0010Ý\u0001\u001a\t\u0012\u0005\u0012\u00030Þ\u000107X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bß\u0001\u0010:\"\u0005\bà\u0001\u0010<R \u0010á\u0001\u001a\u00030â\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R\u001d\u0010ç\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bè\u0001\u0010\u0007\"\u0005\bé\u0001\u0010\t¨\u0006ë\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "", "<init>", "()V", "audioDescription", "", "getAudioDescription", "()Ljava/lang/String;", "setAudioDescription", "(Ljava/lang/String;)V", "audioImage", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getAudioImage", "()Ljava/util/Map;", "setAudioImage", "(Ljava/util/Map;)V", "audioTitle", "getAudioTitle", "setAudioTitle", "disneyGeniePlus", "getDisneyGeniePlus", "setDisneyGeniePlus", "enableTicketModFlow", "", "getEnableTicketModFlow", "()Z", "setEnableTicketModFlow", "(Z)V", "expeditedAccessDescription", "getExpeditedAccessDescription", "setExpeditedAccessDescription", "expeditedAccessHeaderMessage", "getExpeditedAccessHeaderMessage", "setExpeditedAccessHeaderMessage", "expeditedAccessHeaderTitle", "getExpeditedAccessHeaderTitle", "setExpeditedAccessHeaderTitle", "expeditedAccessImage", "getExpeditedAccessImage", "setExpeditedAccessImage", "expeditedAccessLink", "getExpeditedAccessLink", "setExpeditedAccessLink", "expeditedAccessTitle", "getExpeditedAccessTitle", "setExpeditedAccessTitle", "features", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturesData;", "getFeatures", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturesData;", "setFeatures", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturesData;)V", "geniePlusBannerStates", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusBannerStateData;", "getGeniePlusBannerStates", "()Ljava/util/List;", "setGeniePlusBannerStates", "(Ljava/util/List;)V", "priceMinAppVersion", "getPriceMinAppVersion", "setPriceMinAppVersion", "serviceFeatures", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "getServiceFeatures", "setServiceFeatures", "headerDescription", "getHeaderDescription", "setHeaderDescription", "headerTitle", "getHeaderTitle", "setHeaderTitle", "howToPurchaseDescriptionExistingReservation", "getHowToPurchaseDescriptionExistingReservation", "setHowToPurchaseDescriptionExistingReservation", "howToPurchaseDescriptionMixedEntitlements", "getHowToPurchaseDescriptionMixedEntitlements", "setHowToPurchaseDescriptionMixedEntitlements", "howToPurchaseDescriptionModifyPackage", "getHowToPurchaseDescriptionModifyPackage", "setHowToPurchaseDescriptionModifyPackage", "howToPurchaseDescriptionNonModifiableEntitlement", "getHowToPurchaseDescriptionNonModifiableEntitlement", "setHowToPurchaseDescriptionNonModifiableEntitlement", "howToPurchaseDescriptionNonModifiablePackage", "getHowToPurchaseDescriptionNonModifiablePackage", "setHowToPurchaseDescriptionNonModifiablePackage", "howToPurchaseDescriptionOffsitePackage", "getHowToPurchaseDescriptionOffsitePackage", "setHowToPurchaseDescriptionOffsitePackage", "howToPurchaseDescriptionStackedEntitlements", "getHowToPurchaseDescriptionStackedEntitlements", "setHowToPurchaseDescriptionStackedEntitlements", "howToPurchasePhoneNumberThirdParty", "getHowToPurchasePhoneNumberThirdParty", "setHowToPurchasePhoneNumberThirdParty", "howToPurchaseDecriptionThirdParty", "getHowToPurchaseDecriptionThirdParty", "setHowToPurchaseDecriptionThirdParty", "howToPurchaseDescriptionPackageLocked", "getHowToPurchaseDescriptionPackageLocked", "setHowToPurchaseDescriptionPackageLocked", "howToPurchaseTitle", "getHowToPurchaseTitle", "setHowToPurchaseTitle", "howToUpgradeTitle", "getHowToUpgradeTitle", "setHowToUpgradeTitle", "itemIcon", "getItemIcon", "setItemIcon", "itemDescription", "getItemDescription", "setItemDescription", "itemTitle", "getItemTitle", "setItemTitle", "itemTitleStopSales", "getItemTitleStopSales", "setItemTitleStopSales", "itemDescriptionHasGeniePlus", "getItemDescriptionHasGeniePlus", "setItemDescriptionHasGeniePlus", "itemTitleHasGeniePlus", "getItemTitleHasGeniePlus", "setItemTitleHasGeniePlus", "lightningLaneTitle", "getLightningLaneTitle", "setLightningLaneTitle", LottieLoaderFragment.ARG_LOADING_MESSAGE, "getLoadingMessage", "setLoadingMessage", "logo", "getLogo", "setLogo", "modifyPackagesCta", "getModifyPackagesCta", "setModifyPackagesCta", "modifyPackagesDeeplink", "getModifyPackagesDeeplink", "setModifyPackagesDeeplink", "modifyTicketsCta", "getModifyTicketsCta", "setModifyTicketsCta", "photoLensesDescription", "getPhotoLensesDescription", "setPhotoLensesDescription", "photoLensesImage", "getPhotoLensesImage", "setPhotoLensesImage", "photoLensesTitle", "getPhotoLensesTitle", "setPhotoLensesTitle", "photoDescription", "getPhotoDescription", "setPhotoDescription", "photoImage", "getPhotoImage", "setPhotoImage", "photoPassTitle", "getPhotoPassTitle", "setPhotoPassTitle", "photoTitle", "getPhotoTitle", "setPhotoTitle", "price", "getPrice", "setPrice", "purchaseButtonMessage", "getPurchaseButtonMessage", "setPurchaseButtonMessage", "purchaseButtonMessageThirdParty", "getPurchaseButtonMessageThirdParty", "setPurchaseButtonMessageThirdParty", "purchaseButtonPackageLocked", "getPurchaseButtonPackageLocked", "setPurchaseButtonPackageLocked", "purchaseMixedEntitlementsCta", "getPurchaseMixedEntitlementsCta", "setPurchaseMixedEntitlementsCta", "purchaseMixedEntitlementsDeeplink", "getPurchaseMixedEntitlementsDeeplink", "setPurchaseMixedEntitlementsDeeplink", "purchaseStackedEntitlementsCta", "getPurchaseStackedEntitlementsCta", "setPurchaseStackedEntitlementsCta", "purchaseStackedEntitlementsDeeplink", "getPurchaseStackedEntitlementsDeeplink", "setPurchaseStackedEntitlementsDeeplink", "shouldShowPricing", "getShouldShowPricing", "setShouldShowPricing", "skipButtonMessage", "getSkipButtonMessage", "setSkipButtonMessage", "termsAndConditionsHeaderMessage", "getTermsAndConditionsHeaderMessage", "setTermsAndConditionsHeaderMessage", "termsAndConditionsHeaderTitle", "getTermsAndConditionsHeaderTitle", "setTermsAndConditionsHeaderTitle", "termsDescription", "getTermsDescription", "setTermsDescription", "termsLink", "getTermsLink", "setTermsLink", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "unavailableSkip", "getUnavailableSkip", "setUnavailableSkip", "upsellContentBullets", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusUpsellBulletData;", "getUpsellContentBullets", "setUpsellContentBullets", "packagePrice", "", "getPackagePrice", "()I", "setPackagePrice", "(I)V", "cardClickContextId", "getCardClickContextId", "setCardClickContextId", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class GeniePlusData {

    @NotNull
    public static final String KEY = "getGeniePlusScreen";
    private boolean enableTicketModFlow;
    private int packagePrice;

    @Nullable
    private List<GeniePlusFeaturePeekViewData> serviceFeatures;
    private boolean shouldShowPricing;

    @NotNull
    private String audioDescription = "";

    @NotNull
    private Map<String, MediaFileData> audioImage = MapsKt.emptyMap();

    @NotNull
    private String audioTitle = "";

    @NotNull
    private String disneyGeniePlus = "";

    @NotNull
    private String expeditedAccessDescription = "";

    @NotNull
    private String expeditedAccessHeaderMessage = "";

    @NotNull
    private String expeditedAccessHeaderTitle = "";

    @NotNull
    private Map<String, MediaFileData> expeditedAccessImage = MapsKt.emptyMap();

    @NotNull
    private String expeditedAccessLink = "";

    @NotNull
    private String expeditedAccessTitle = "";

    @NotNull
    private GeniePlusFeaturesData features = new GeniePlusFeaturesData();

    @NotNull
    private List<GeniePlusBannerStateData> geniePlusBannerStates = CollectionsKt.emptyList();

    @NotNull
    private String priceMinAppVersion = "";

    @NotNull
    private String headerDescription = "";

    @NotNull
    private String headerTitle = "";

    @NotNull
    private String howToPurchaseDescriptionExistingReservation = "";

    @NotNull
    private String howToPurchaseDescriptionMixedEntitlements = "";

    @NotNull
    private String howToPurchaseDescriptionModifyPackage = "";

    @NotNull
    private String howToPurchaseDescriptionNonModifiableEntitlement = "";

    @NotNull
    private String howToPurchaseDescriptionNonModifiablePackage = "";

    @NotNull
    private String howToPurchaseDescriptionOffsitePackage = "";

    @NotNull
    private String howToPurchaseDescriptionStackedEntitlements = "";

    @NotNull
    private String howToPurchasePhoneNumberThirdParty = "";

    @NotNull
    private String howToPurchaseDecriptionThirdParty = "";

    @NotNull
    private String howToPurchaseDescriptionPackageLocked = "";

    @NotNull
    private String howToPurchaseTitle = "";

    @NotNull
    private String howToUpgradeTitle = "";

    @NotNull
    private String itemIcon = "";

    @NotNull
    private String itemDescription = "";

    @NotNull
    private String itemTitle = "";

    @NotNull
    private String itemTitleStopSales = "";

    @NotNull
    private String itemDescriptionHasGeniePlus = "";

    @NotNull
    private String itemTitleHasGeniePlus = "";

    @NotNull
    private String lightningLaneTitle = "";

    @NotNull
    private String loadingMessage = "";

    @NotNull
    private Map<String, MediaFileData> logo = MapsKt.emptyMap();

    @NotNull
    private String modifyPackagesCta = "";

    @NotNull
    private String modifyPackagesDeeplink = "";

    @NotNull
    private String modifyTicketsCta = "";

    @NotNull
    private String photoLensesDescription = "";

    @NotNull
    private Map<String, MediaFileData> photoLensesImage = MapsKt.emptyMap();

    @NotNull
    private String photoLensesTitle = "";

    @NotNull
    private String photoDescription = "";

    @NotNull
    private Map<String, MediaFileData> photoImage = MapsKt.emptyMap();

    @NotNull
    private String photoPassTitle = "";

    @NotNull
    private String photoTitle = "";

    @NotNull
    private String price = "";

    @NotNull
    private String purchaseButtonMessage = "";

    @NotNull
    private String purchaseButtonMessageThirdParty = "";

    @NotNull
    private String purchaseButtonPackageLocked = "";

    @NotNull
    private String purchaseMixedEntitlementsCta = "";

    @NotNull
    private String purchaseMixedEntitlementsDeeplink = "";

    @NotNull
    private String purchaseStackedEntitlementsCta = "";

    @NotNull
    private String purchaseStackedEntitlementsDeeplink = "";

    @NotNull
    private String skipButtonMessage = "";

    @NotNull
    private String termsAndConditionsHeaderMessage = "";

    @NotNull
    private String termsAndConditionsHeaderTitle = "";

    @NotNull
    private String termsDescription = "";

    @NotNull
    private String termsLink = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String unavailableSkip = "";

    @NotNull
    private List<GeniePlusUpsellBulletData> upsellContentBullets = CollectionsKt.emptyList();

    @NotNull
    private String cardClickContextId = "com.disney.itinerary.genieoffer";

    @NotNull
    public final String getAudioDescription() {
        return this.audioDescription;
    }

    @NotNull
    public final Map<String, MediaFileData> getAudioImage() {
        return this.audioImage;
    }

    @NotNull
    public final String getAudioTitle() {
        return this.audioTitle;
    }

    @NotNull
    public final String getCardClickContextId() {
        return this.cardClickContextId;
    }

    @NotNull
    public final String getDisneyGeniePlus() {
        return this.disneyGeniePlus;
    }

    public final boolean getEnableTicketModFlow() {
        return this.enableTicketModFlow;
    }

    @NotNull
    public final String getExpeditedAccessDescription() {
        return this.expeditedAccessDescription;
    }

    @NotNull
    public final String getExpeditedAccessHeaderMessage() {
        return this.expeditedAccessHeaderMessage;
    }

    @NotNull
    public final String getExpeditedAccessHeaderTitle() {
        return this.expeditedAccessHeaderTitle;
    }

    @NotNull
    public final Map<String, MediaFileData> getExpeditedAccessImage() {
        return this.expeditedAccessImage;
    }

    @NotNull
    public final String getExpeditedAccessLink() {
        return this.expeditedAccessLink;
    }

    @NotNull
    public final String getExpeditedAccessTitle() {
        return this.expeditedAccessTitle;
    }

    @NotNull
    public final GeniePlusFeaturesData getFeatures() {
        return this.features;
    }

    @NotNull
    public final List<GeniePlusBannerStateData> getGeniePlusBannerStates() {
        return this.geniePlusBannerStates;
    }

    @NotNull
    public final String getHeaderDescription() {
        return this.headerDescription;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final String getHowToPurchaseDecriptionThirdParty() {
        return this.howToPurchaseDecriptionThirdParty;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionExistingReservation() {
        return this.howToPurchaseDescriptionExistingReservation;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionMixedEntitlements() {
        return this.howToPurchaseDescriptionMixedEntitlements;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionModifyPackage() {
        return this.howToPurchaseDescriptionModifyPackage;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionNonModifiableEntitlement() {
        return this.howToPurchaseDescriptionNonModifiableEntitlement;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionNonModifiablePackage() {
        return this.howToPurchaseDescriptionNonModifiablePackage;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionOffsitePackage() {
        return this.howToPurchaseDescriptionOffsitePackage;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionPackageLocked() {
        return this.howToPurchaseDescriptionPackageLocked;
    }

    @NotNull
    public final String getHowToPurchaseDescriptionStackedEntitlements() {
        return this.howToPurchaseDescriptionStackedEntitlements;
    }

    @NotNull
    public final String getHowToPurchasePhoneNumberThirdParty() {
        return this.howToPurchasePhoneNumberThirdParty;
    }

    @NotNull
    public final String getHowToPurchaseTitle() {
        return this.howToPurchaseTitle;
    }

    @NotNull
    public final String getHowToUpgradeTitle() {
        return this.howToUpgradeTitle;
    }

    @NotNull
    public final String getItemDescription() {
        return this.itemDescription;
    }

    @NotNull
    public final String getItemDescriptionHasGeniePlus() {
        return this.itemDescriptionHasGeniePlus;
    }

    @NotNull
    public final String getItemIcon() {
        return this.itemIcon;
    }

    @NotNull
    public final String getItemTitle() {
        return this.itemTitle;
    }

    @NotNull
    public final String getItemTitleHasGeniePlus() {
        return this.itemTitleHasGeniePlus;
    }

    @NotNull
    public final String getItemTitleStopSales() {
        return this.itemTitleStopSales;
    }

    @NotNull
    public final String getLightningLaneTitle() {
        return this.lightningLaneTitle;
    }

    @NotNull
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    @NotNull
    public final Map<String, MediaFileData> getLogo() {
        return this.logo;
    }

    @NotNull
    public final String getModifyPackagesCta() {
        return this.modifyPackagesCta;
    }

    @NotNull
    public final String getModifyPackagesDeeplink() {
        return this.modifyPackagesDeeplink;
    }

    @NotNull
    public final String getModifyTicketsCta() {
        return this.modifyTicketsCta;
    }

    public final int getPackagePrice() {
        return this.packagePrice;
    }

    @NotNull
    public final String getPhotoDescription() {
        return this.photoDescription;
    }

    @NotNull
    public final Map<String, MediaFileData> getPhotoImage() {
        return this.photoImage;
    }

    @NotNull
    public final String getPhotoLensesDescription() {
        return this.photoLensesDescription;
    }

    @NotNull
    public final Map<String, MediaFileData> getPhotoLensesImage() {
        return this.photoLensesImage;
    }

    @NotNull
    public final String getPhotoLensesTitle() {
        return this.photoLensesTitle;
    }

    @NotNull
    public final String getPhotoPassTitle() {
        return this.photoPassTitle;
    }

    @NotNull
    public final String getPhotoTitle() {
        return this.photoTitle;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPriceMinAppVersion() {
        return this.priceMinAppVersion;
    }

    @NotNull
    public final String getPurchaseButtonMessage() {
        return this.purchaseButtonMessage;
    }

    @NotNull
    public final String getPurchaseButtonMessageThirdParty() {
        return this.purchaseButtonMessageThirdParty;
    }

    @NotNull
    public final String getPurchaseButtonPackageLocked() {
        return this.purchaseButtonPackageLocked;
    }

    @NotNull
    public final String getPurchaseMixedEntitlementsCta() {
        return this.purchaseMixedEntitlementsCta;
    }

    @NotNull
    public final String getPurchaseMixedEntitlementsDeeplink() {
        return this.purchaseMixedEntitlementsDeeplink;
    }

    @NotNull
    public final String getPurchaseStackedEntitlementsCta() {
        return this.purchaseStackedEntitlementsCta;
    }

    @NotNull
    public final String getPurchaseStackedEntitlementsDeeplink() {
        return this.purchaseStackedEntitlementsDeeplink;
    }

    @Nullable
    public final List<GeniePlusFeaturePeekViewData> getServiceFeatures() {
        return this.serviceFeatures;
    }

    public final boolean getShouldShowPricing() {
        return this.shouldShowPricing;
    }

    @NotNull
    public final String getSkipButtonMessage() {
        return this.skipButtonMessage;
    }

    @NotNull
    public final String getTermsAndConditionsHeaderMessage() {
        return this.termsAndConditionsHeaderMessage;
    }

    @NotNull
    public final String getTermsAndConditionsHeaderTitle() {
        return this.termsAndConditionsHeaderTitle;
    }

    @NotNull
    public final String getTermsDescription() {
        return this.termsDescription;
    }

    @NotNull
    public final String getTermsLink() {
        return this.termsLink;
    }

    @NotNull
    public final String getUnavailableDescription() {
        return this.unavailableDescription;
    }

    @NotNull
    public final String getUnavailableHeader() {
        return this.unavailableHeader;
    }

    @NotNull
    public final String getUnavailableSkip() {
        return this.unavailableSkip;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    @NotNull
    public final List<GeniePlusUpsellBulletData> getUpsellContentBullets() {
        return this.upsellContentBullets;
    }

    public final void setAudioDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioDescription = str;
    }

    public final void setAudioImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.audioImage = map;
    }

    public final void setAudioTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioTitle = str;
    }

    public final void setCardClickContextId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardClickContextId = str;
    }

    public final void setDisneyGeniePlus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.disneyGeniePlus = str;
    }

    public final void setEnableTicketModFlow(boolean z) {
        this.enableTicketModFlow = z;
    }

    public final void setExpeditedAccessDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expeditedAccessDescription = str;
    }

    public final void setExpeditedAccessHeaderMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expeditedAccessHeaderMessage = str;
    }

    public final void setExpeditedAccessHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expeditedAccessHeaderTitle = str;
    }

    public final void setExpeditedAccessImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.expeditedAccessImage = map;
    }

    public final void setExpeditedAccessLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expeditedAccessLink = str;
    }

    public final void setExpeditedAccessTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expeditedAccessTitle = str;
    }

    public final void setFeatures(@NotNull GeniePlusFeaturesData geniePlusFeaturesData) {
        Intrinsics.checkNotNullParameter(geniePlusFeaturesData, "<set-?>");
        this.features = geniePlusFeaturesData;
    }

    public final void setGeniePlusBannerStates(@NotNull List<GeniePlusBannerStateData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.geniePlusBannerStates = list;
    }

    public final void setHeaderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescription = str;
    }

    public final void setHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerTitle = str;
    }

    public final void setHowToPurchaseDecriptionThirdParty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDecriptionThirdParty = str;
    }

    public final void setHowToPurchaseDescriptionExistingReservation(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionExistingReservation = str;
    }

    public final void setHowToPurchaseDescriptionMixedEntitlements(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionMixedEntitlements = str;
    }

    public final void setHowToPurchaseDescriptionModifyPackage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionModifyPackage = str;
    }

    public final void setHowToPurchaseDescriptionNonModifiableEntitlement(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionNonModifiableEntitlement = str;
    }

    public final void setHowToPurchaseDescriptionNonModifiablePackage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionNonModifiablePackage = str;
    }

    public final void setHowToPurchaseDescriptionOffsitePackage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionOffsitePackage = str;
    }

    public final void setHowToPurchaseDescriptionPackageLocked(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionPackageLocked = str;
    }

    public final void setHowToPurchaseDescriptionStackedEntitlements(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseDescriptionStackedEntitlements = str;
    }

    public final void setHowToPurchasePhoneNumberThirdParty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchasePhoneNumberThirdParty = str;
    }

    public final void setHowToPurchaseTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToPurchaseTitle = str;
    }

    public final void setHowToUpgradeTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.howToUpgradeTitle = str;
    }

    public final void setItemDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemDescription = str;
    }

    public final void setItemDescriptionHasGeniePlus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemDescriptionHasGeniePlus = str;
    }

    public final void setItemIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemIcon = str;
    }

    public final void setItemTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemTitle = str;
    }

    public final void setItemTitleHasGeniePlus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemTitleHasGeniePlus = str;
    }

    public final void setItemTitleStopSales(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemTitleStopSales = str;
    }

    public final void setLightningLaneTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lightningLaneTitle = str;
    }

    public final void setLoadingMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingMessage = str;
    }

    public final void setLogo(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.logo = map;
    }

    public final void setModifyPackagesCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPackagesCta = str;
    }

    public final void setModifyPackagesDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPackagesDeeplink = str;
    }

    public final void setModifyTicketsCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyTicketsCta = str;
    }

    public final void setPackagePrice(int i) {
        this.packagePrice = i;
    }

    public final void setPhotoDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoDescription = str;
    }

    public final void setPhotoImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.photoImage = map;
    }

    public final void setPhotoLensesDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoLensesDescription = str;
    }

    public final void setPhotoLensesImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.photoLensesImage = map;
    }

    public final void setPhotoLensesTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoLensesTitle = str;
    }

    public final void setPhotoPassTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoPassTitle = str;
    }

    public final void setPhotoTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoTitle = str;
    }

    public final void setPrice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.price = str;
    }

    public final void setPriceMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.priceMinAppVersion = str;
    }

    public final void setPurchaseButtonMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseButtonMessage = str;
    }

    public final void setPurchaseButtonMessageThirdParty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseButtonMessageThirdParty = str;
    }

    public final void setPurchaseButtonPackageLocked(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseButtonPackageLocked = str;
    }

    public final void setPurchaseMixedEntitlementsCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseMixedEntitlementsCta = str;
    }

    public final void setPurchaseMixedEntitlementsDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseMixedEntitlementsDeeplink = str;
    }

    public final void setPurchaseStackedEntitlementsCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseStackedEntitlementsCta = str;
    }

    public final void setPurchaseStackedEntitlementsDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchaseStackedEntitlementsDeeplink = str;
    }

    public final void setServiceFeatures(@Nullable List<GeniePlusFeaturePeekViewData> list) {
        this.serviceFeatures = list;
    }

    public final void setShouldShowPricing(boolean z) {
        this.shouldShowPricing = z;
    }

    public final void setSkipButtonMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skipButtonMessage = str;
    }

    public final void setTermsAndConditionsHeaderMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsAndConditionsHeaderMessage = str;
    }

    public final void setTermsAndConditionsHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsAndConditionsHeaderTitle = str;
    }

    public final void setTermsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsDescription = str;
    }

    public final void setTermsLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsLink = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableSkip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableSkip = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }

    public final void setUpsellContentBullets(@NotNull List<GeniePlusUpsellBulletData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.upsellContentBullets = list;
    }
}
