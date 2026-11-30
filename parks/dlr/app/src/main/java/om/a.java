package om;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.dto.DscribeDeeplinkDTOV2;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.dto.DscribeTitleDTO;
import com.disney.wdpro.facility.dto.SignInDTO;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.CardMedia;
import com.disney.wdpro.facility.model.CardTitle;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.SignInModule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lom/a;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/facility/model/SignInModule;", "<init>", "()V", "", "Lcom/disney/wdpro/facility/dto/DscribeDeeplinkDTOV2;", t.CTAS_PROPERTY, "", DineCrashHelper.DINE_RESERVATION_TYPE, "Lcom/disney/wdpro/facility/model/CTA;", "a", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/CTA;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "map", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignInModuleDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignInModuleDeserializer.kt\ncom/disney/wdpro/dash/deserializer/SignInModuleDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class a implements b0<SignInModule> {

    /* JADX INFO: renamed from: om.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"om/a$a", "Lcom/fasterxml/jackson/core/type/TypeReference;", "Lcom/disney/wdpro/facility/dto/SignInDTO;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0141a extends TypeReference<SignInDTO> {
        C0141a() {
        }
    }

    private final CTA a(List<? extends DscribeDeeplinkDTOV2> ctas, String type) {
        DscribeDeeplinkDTOV2 dscribeDeeplinkDTOV2;
        String url;
        Object next;
        if (ctas != null) {
            Iterator<T> it = ctas.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DscribeDeeplinkDTOV2) next).getType(), type));
            dscribeDeeplinkDTOV2 = (DscribeDeeplinkDTOV2) next;
        } else {
            dscribeDeeplinkDTOV2 = null;
        }
        if (dscribeDeeplinkDTOV2 == null || (url = dscribeDeeplinkDTOV2.getUrl()) == null) {
            return null;
        }
        String accessibility = dscribeDeeplinkDTOV2.getAccessibility();
        DynamicAnalytics analytics = dscribeDeeplinkDTOV2.getAnalytics();
        String action = analytics != null ? analytics.getAction() : null;
        String text = dscribeDeeplinkDTOV2.getText();
        DynamicAnalytics analytics2 = dscribeDeeplinkDTOV2.getAnalytics();
        return new CTA(accessibility, action, text, url, (String) null, analytics2 != null ? analytics2.getData() : null, (String) null, dscribeDeeplinkDTOV2.getAnalytics());
    }

    @Override // com.disney.wdpro.dash.couchbase.b0
    @NotNull
    public List<SignInModule> deserialize(@NotNull ObjectMapper objectMapper, @Nullable Map<String, ? extends Object> map) {
        CardTitle cardTitle;
        String url;
        String text;
        Collection<? extends Object> collectionValues;
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        CardMedia cardMedia = null;
        SignInDTO signInDTO = (SignInDTO) objectMapper.convertValue((map == null || (collectionValues = map.values()) == null) ? null : CollectionsKt.firstOrNull(collectionValues), new C0141a());
        if (signInDTO != null) {
            String moduleId = signInDTO.getModuleId();
            String minAppVersion = signInDTO.getMinAppVersion();
            String templateId = signInDTO.getTemplateId();
            DscribeTitleDTO title = signInDTO.getTitle();
            if (title == null || (text = title.getText()) == null) {
                cardTitle = null;
            } else {
                DscribeTitleDTO title2 = signInDTO.getTitle();
                Intrinsics.checkNotNull(title2);
                cardTitle = new CardTitle(text, title2.getAccessibility());
            }
            DscribeMediaDTO media = signInDTO.getMedia();
            if (media != null && (url = media.getUrl()) != null) {
                DscribeMediaDTO media2 = signInDTO.getMedia();
                Intrinsics.checkNotNull(media2);
                String str = media2.accessibility;
                DscribeMediaDTO media3 = signInDTO.getMedia();
                Intrinsics.checkNotNull(media3);
                cardMedia = new CardMedia(url, str, media3.type);
            }
            CardMedia cardMedia2 = cardMedia;
            List<? extends DscribeDeeplinkDTOV2> ctas = signInDTO.getCtas();
            String str2 = DscribeDeeplinkDTOV2.PRIMARY_CTA_TYPE;
            Intrinsics.checkNotNullExpressionValue(str2, "PRIMARY_CTA_TYPE");
            CTA ctaA = a(ctas, str2);
            List<? extends DscribeDeeplinkDTOV2> ctas2 = signInDTO.getCtas();
            String str3 = DscribeDeeplinkDTOV2.SECONDARY_CTA_TYPE;
            Intrinsics.checkNotNullExpressionValue(str3, "SECONDARY_CTA_TYPE");
            List<SignInModule> listListOf = CollectionsKt.listOf(new SignInModule(moduleId, minAppVersion, templateId, cardTitle, cardMedia2, ctaA, a(ctas2, str3), signInDTO.getAnalyticsListValue()));
            if (listListOf != null) {
                return listListOf;
            }
        }
        return CollectionsKt.emptyList();
    }
}
