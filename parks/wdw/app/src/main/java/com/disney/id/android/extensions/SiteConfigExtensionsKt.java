package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.model.Content;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Disclosure;
import com.disney.id.android.model.Document;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.LegalContent;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.LegalDocument;
import com.disney.id.android.model.PlainTextLink;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.model.TextLink;
import com.disney.id.android.model.UIConfig;
import com.disney.id.android.streaminginterface.GrantExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002H\u0000\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0000\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0000¨\u0006\u0015"}, d2 = {"getDeviceRegistrationStrategy", "Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "Lcom/disney/id/android/model/SiteConfig;", "getBiometricsEnabled", C4Constants.LogDomain.DEFAULT, "deviceForBridge", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "holder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "toDisclosure", "Lcom/disney/id/android/model/Disclosure;", "Lcom/disney/id/android/model/LegalDisclosure;", "toContent", "Lcom/disney/id/android/model/Content;", "Lcom/disney/id/android/model/LegalContent;", "toDocument", "Lcom/disney/id/android/model/Document;", "Lcom/disney/id/android/model/LegalDocument;", "toTextLink", "Lcom/disney/id/android/model/TextLink;", "Lcom/disney/id/android/model/PlainTextLink;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSiteConfigExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigExtensions.kt\ncom/disney/id/android/extensions/SiteConfigExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1563#2:83\n1634#2,3:84\n1563#2:87\n1634#2,3:88\n*S KotlinDebug\n*F\n+ 1 SiteConfigExtensions.kt\ncom/disney/id/android/extensions/SiteConfigExtensionsKt\n*L\n61#1:83\n61#1:84,3\n67#1:87\n67#1:88,3\n*E\n"})
public final class SiteConfigExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceRegistrationStrategy.values().length];
            try {
                iArr[DeviceRegistrationStrategy.STREAMING_REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStrategy.BOTH_REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceRegistrationStrategy.UNIFIED_REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceRegistrationStrategy.UPGRADE_TO_UNIFIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final RegisteredDevice deviceForBridge(@Nullable SiteConfig siteConfig, @NotNull RegisteredDeviceHolder registeredDeviceHolder) throws NoWhenBranchMatchedException {
        RegisteredDevice registeredDeviceAsRegisteredDevice;
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "holder");
        int i = WhenMappings.$EnumSwitchMapping$0[getDeviceRegistrationStrategy(siteConfig).ordinal()];
        if (i == 1) {
            Grant streamingGrant = registeredDeviceHolder.getStreamingGrant();
            if (streamingGrant != null) {
                return GrantExtensionsKt.asRegisteredDevice(streamingGrant);
            }
            return null;
        }
        if (i == 2) {
            Grant streamingGrant2 = registeredDeviceHolder.getStreamingGrant();
            return (streamingGrant2 == null || (registeredDeviceAsRegisteredDevice = GrantExtensionsKt.asRegisteredDevice(streamingGrant2)) == null) ? registeredDeviceHolder.get() : registeredDeviceAsRegisteredDevice;
        }
        if (i == 3 || i == 4) {
            return registeredDeviceHolder.get();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean getBiometricsEnabled(@Nullable SiteConfig siteConfig) {
        UIConfig uiConfig;
        Boolean biometricsEnabled;
        if (siteConfig == null || (uiConfig = siteConfig.getUiConfig()) == null || (biometricsEnabled = uiConfig.getBiometricsEnabled()) == null) {
            return true;
        }
        return biometricsEnabled.booleanValue();
    }

    @NotNull
    public static final DeviceRegistrationStrategy getDeviceRegistrationStrategy(@Nullable SiteConfig siteConfig) {
        UIConfig uiConfig;
        DeviceRegistrationStrategy deviceRegistrationStrategy;
        return (siteConfig == null || (uiConfig = siteConfig.getUiConfig()) == null || (deviceRegistrationStrategy = uiConfig.getDeviceRegistrationStrategy()) == null) ? DeviceRegistrationStrategy.UNIFIED_REGISTER : deviceRegistrationStrategy;
    }

    @NotNull
    public static final Content toContent(@NotNull LegalContent legalContent) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(legalContent, "<this>");
        String text = legalContent.getText();
        List<PlainTextLink> links = legalContent.getLinks();
        if (links != null) {
            List<PlainTextLink> list = links;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toTextLink((PlainTextLink) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new Content(text, arrayList);
    }

    @NotNull
    public static final Disclosure toDisclosure(@NotNull LegalDisclosure legalDisclosure) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(legalDisclosure, "<this>");
        String disclosureCode = legalDisclosure.getDisclosureCode();
        Boolean requiresActiveConsent = legalDisclosure.getRequiresActiveConsent();
        Boolean requiresActiveReview = legalDisclosure.getRequiresActiveReview();
        Boolean canBeDeferred = legalDisclosure.getCanBeDeferred();
        String sortingTag = legalDisclosure.getSortingTag();
        String ruleType = legalDisclosure.getRuleType();
        List<LegalDocument> documents = legalDisclosure.getDocuments();
        if (documents != null) {
            List<LegalDocument> list = documents;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toDocument((LegalDocument) it.next()));
            }
        } else {
            arrayList = null;
        }
        LegalContent content = legalDisclosure.getContent();
        return new Disclosure(disclosureCode, requiresActiveConsent, requiresActiveReview, canBeDeferred, sortingTag, ruleType, arrayList, content != null ? toContent(content) : null);
    }

    @NotNull
    public static final Document toDocument(@NotNull LegalDocument legalDocument) {
        Intrinsics.checkNotNullParameter(legalDocument, "<this>");
        return new Document(legalDocument.getDocumentCode(), legalDocument.getTitle());
    }

    @NotNull
    public static final TextLink toTextLink(@NotNull PlainTextLink plainTextLink) {
        Intrinsics.checkNotNullParameter(plainTextLink, "<this>");
        return new TextLink(plainTextLink.getLabel(), plainTextLink.getStart(), plainTextLink.getText(), plainTextLink.getDocumentCode(), plainTextLink.getHref());
    }
}
