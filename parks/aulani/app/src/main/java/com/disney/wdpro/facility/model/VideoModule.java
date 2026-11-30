package com.disney.wdpro.facility.model;

import android.net.Uri;
import com.disney.wdpro.facility.dto.CardDTO;
import com.disney.wdpro.facility.dto.ConfigurationsDTO;
import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.dto.ModuleDTO;
import com.disney.wdpro.facility.dto.VideoConfigurationDTO;
import com.disney.wdpro.facility.dto.VideoItemConfigurationDTO;
import com.disney.wdpro.facility.dto.VideoModuleDTO;
import com.disney.wdpro.facility.dto.VideoSectionDTO;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.common.base.Function;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class VideoModule implements Serializable {
    private static final String HEADER = "header";
    private static final String IN_PARK_VIDEOS = "inParkVideos";
    private static final String OFF_PARK_VIDEOS = "offParkVideos";
    private static final String PRIMARY_CTA = "primaryCta";
    private static final String SECONDARY_CTA = "secondaryCta";
    private static final String VIDEO_CTX_PARAM = "CTX";
    private String analyticsListValue;
    private Card card;
    private String deeplink;
    private String id;
    private CardsListVariant inPark;
    private CardsListVariant offPark;
    private CTA primaryCta;
    private CTA secondaryCta;
    private String subtitle;
    private String title;
    private String cardTitle = null;
    private String cardDeepLink = null;

    @JsonCreator
    public VideoModule(@JsonProperty("descriptions") List<ModuleDTO<VideoSectionDTO, VideoConfigurationDTO>> list, @JsonProperty("configurations") ConfigurationsDTO configurationsDTO, @JsonProperty("modules") List<VideoModuleDTO> list2) {
        DscribeDeeplinkDTO dscribeDeeplinkDTO;
        for (ModuleDTO<VideoSectionDTO, VideoConfigurationDTO> moduleDTO : list) {
            String id = moduleDTO.getId();
            this.id = id;
            id.hashCode();
            switch (id) {
                case "primaryCta":
                    this.primaryCta = new CTA(((VideoSectionDTO) moduleDTO.getSections()).getAccessibleText(), ((VideoSectionDTO) moduleDTO.getSections()).getAnalyticsAction(), ((VideoSectionDTO) moduleDTO.getSections()).getText(), moduleDTO.getDeepLinks().get(0).href);
                    break;
                case "header":
                    this.title = ((VideoSectionDTO) moduleDTO.getSections()).getTitle();
                    this.subtitle = ((VideoSectionDTO) moduleDTO.getSections()).getSubtitle();
                    break;
                case "secondaryCta":
                    this.secondaryCta = new CTA(((VideoSectionDTO) moduleDTO.getSections()).getAccessibleText(), ((VideoSectionDTO) moduleDTO.getSections()).getAnalyticsAction(), ((VideoSectionDTO) moduleDTO.getSections()).getText(), moduleDTO.getDeepLinks().get(0).href);
                    break;
            }
            if (moduleDTO.getDeepLinks() != null && (dscribeDeeplinkDTO = moduleDTO.getDeepLinks().get(0)) != null) {
                this.deeplink = dscribeDeeplinkDTO.href;
            }
        }
        this.analyticsListValue = configurationsDTO.getAnalyticsListValue();
        getVideosFromDTO(list2);
    }

    private void getVideosFromDTO(List<VideoModuleDTO> list) {
        for (VideoModuleDTO videoModuleDTO : list) {
            ImmutableList list2 = FluentIterable.from(videoModuleDTO.modules).transform(new Function() { // from class: com.disney.wdpro.facility.model.VideoModule$$ExternalSyntheticLambda0
                public final Object apply(Object obj) {
                    return this.f$0.m502x8a3ab65f((CardDTO) obj);
                }
            }).toList();
            if (videoModuleDTO.getId().equals(IN_PARK_VIDEOS)) {
                this.inPark = new CardsListVariant(list2, Boolean.valueOf(videoModuleDTO.getConfigurations().getVisible()));
            } else if (videoModuleDTO.getId().equals(OFF_PARK_VIDEOS)) {
                this.offPark = new CardsListVariant(list2, Boolean.valueOf(videoModuleDTO.getConfigurations().getVisible()));
            }
        }
    }

    /* JADX INFO: renamed from: lambda$getVideosFromDTO$0$com-disney-wdpro-facility-model-VideoModule, reason: not valid java name */
    /* synthetic */ Card m502x8a3ab65f(CardDTO cardDTO) {
        String subtitle;
        String str;
        List<Float> chapterBreaks;
        String str2;
        String str3;
        if (cardDTO.getSections() != null) {
            String title = cardDTO.getSections().getTitle();
            subtitle = cardDTO.getSections().getSubtitle();
            str = title;
        } else {
            subtitle = null;
            str = null;
        }
        VideoItemConfigurationDTO configurations = cardDTO.getConfigurations();
        String analyticsTitle = cardDTO.getConfigurations().getAnalyticsTitle();
        if (configurations != null) {
            String lob = configurations.getLob();
            String campaignCode = configurations.getCampaignCode();
            chapterBreaks = configurations.getChapterBreaks();
            str3 = lob;
            str2 = campaignCode;
        } else {
            chapterBreaks = null;
            str2 = null;
            str3 = null;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        ArrayNode arrayNodeCreateArrayNode = objectMapper.createArrayNode();
        JsonNode jsonNodeCreateObjectNode = objectMapper.createObjectNode();
        Iterator<DscribeDeeplinkDTO> it = cardDTO.getDeepLinks().iterator();
        boolean zDeeplinkHasCTXQueryParam = false;
        while (true) {
            if (!it.hasNext()) {
                if (arrayNodeCreateArrayNode.size() > 0) {
                    jsonNodeCreateObjectNode.putPOJO("additionalCtas", arrayNodeCreateArrayNode);
                }
                if (str2 != null) {
                    jsonNodeCreateObjectNode.put("campaignCode", str2);
                }
                if (chapterBreaks != null && !chapterBreaks.isEmpty()) {
                    jsonNodeCreateObjectNode.putPOJO("chapterBreaks", chapterBreaks);
                }
                if (analyticsTitle != null) {
                    jsonNodeCreateObjectNode.put("analyticsTitle", analyticsTitle);
                }
                if (str != null) {
                    jsonNodeCreateObjectNode.put("title", str);
                }
                if (subtitle != null) {
                    jsonNodeCreateObjectNode.put("subtitle", subtitle);
                }
                String url = null;
                String url2 = null;
                for (DscribeMediaDTO dscribeMediaDTO : cardDTO.getMedia()) {
                    String str4 = dscribeMediaDTO.id;
                    str4.hashCode();
                    switch (str4) {
                        case "thumbnailGif":
                            url = dscribeMediaDTO.getUrl();
                            break;
                        case "video":
                            jsonNodeCreateObjectNode.put("videoURL", dscribeMediaDTO.getUrl());
                            break;
                        case "thumbnail":
                            url2 = dscribeMediaDTO.getUrl();
                            break;
                    }
                }
                if (zDeeplinkHasCTXQueryParam) {
                    jsonNodeCreateObjectNode = null;
                }
                return new Card(new CardCTA(jsonNodeCreateObjectNode, this.cardDeepLink, str2, str), url, url2, str2, analyticsTitle, str, this.id, str3);
            }
            DscribeDeeplinkDTO next = it.next();
            String str5 = next.id;
            str5.hashCode();
            switch (str5) {
                case "additionalCtas":
                    ObjectNode objectNodeCreateObjectNode = objectMapper.createObjectNode();
                    objectNodeCreateObjectNode.put("ctaDeeplink", next.href);
                    objectNodeCreateObjectNode.put("ctaText", next.title);
                    arrayNodeCreateArrayNode.add(objectNodeCreateObjectNode);
                    continue;
                    objectMapper = objectMapper;
                    break;
                case "cta":
                    jsonNodeCreateObjectNode.put("ctaDeeplink", next.href);
                    jsonNodeCreateObjectNode.put("ctaText", next.title);
                    break;
                case "card":
                    String str6 = next.href;
                    this.cardDeepLink = str6;
                    zDeeplinkHasCTXQueryParam = deeplinkHasCTXQueryParam(str6);
                    this.cardTitle = next.title;
                    break;
            }
            objectMapper = objectMapper;
        }
    }

    public String getId() {
        return this.id;
    }

    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public CardsListVariant getInPark() {
        return this.inPark;
    }

    public CardsListVariant getOffPark() {
        return this.offPark;
    }

    private boolean deeplinkHasCTXQueryParam(String str) {
        return (str == null || Uri.parse(str).getQueryParameter("CTX") == null) ? false : true;
    }
}
