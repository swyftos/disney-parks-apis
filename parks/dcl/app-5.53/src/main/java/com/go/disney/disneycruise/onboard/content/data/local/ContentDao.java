package com.go.disney.disneycruise.onboard.content.data.local;

import android.text.TextUtils;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.data.content.model.Article;
import com.go.disney.disneycruise.onboard.data.content.model.DestinationInfoTopic;
import com.go.disney.disneycruise.onboard.data.content.model.HelpCenterTopic;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.PortTipsTopic;
import com.go.disney.disneycruise.onboard.data.content.model.ShipTipsTopic;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class ContentDao {
    abstract void deleteArticles();

    abstract void deleteDestinationInfoTopics();

    abstract void deleteHelpCenterTopics();

    abstract void deletePortTipsTopics();

    abstract void deletePorts();

    abstract void deleteShipDecks();

    abstract void deleteShipTipsTopics();

    abstract void deleteSpotlightTopics();

    abstract void deleteVoyageDays();

    abstract void insertArticles(List<Article> articles);

    abstract void insertDestinationInfoTopics(List<DestinationInfoTopic> destinationInfoTopics);

    abstract void insertHelpCenterTopics(List<HelpCenterTopic> helpCenterTopics);

    abstract void insertPortTipsTopics(List<PortTipsTopic> portTipsTopics);

    abstract void insertPorts(List<Port> ports);

    abstract void insertShipDecks(List<ShipDeck> shipDecks);

    abstract void insertShipTipsTopics(List<ShipTipsTopic> shipTipsTopics);

    abstract void insertSpotlightTopics(List<SpotlightTopic> spotlightTopics);

    abstract void insertVoyageDays(List<VoyageCalendarDay> voyageCalendarDays);

    public void update(ContentTmp contentTmp) {
        updateShipDecks(contentTmp.getShip().getDecks());
        updateVoyageDays(contentTmp.getVoyageDays());
        updatePorts(contentTmp.getPorts());
        updateArticles(contentTmp.getArticles());
        updateHelpCenterTopics(contentTmp.getHelpCenterTopicList());
        updateShipTipsTopics(contentTmp.getShipTipsTopicList());
    }

    public void updateShipDecks(List<ShipDeck> shipDecks) {
        if (shipDecks == null) {
            return;
        }
        deleteShipDecks();
        insertShipDecks(shipDecks);
    }

    public void updateVoyageDays(List<VoyageCalendarDay> voyageCalendarDays) {
        if (voyageCalendarDays == null) {
            return;
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        ArrayList arrayListNewArrayList2 = Lists.newArrayList();
        ArrayList arrayListNewArrayList3 = Lists.newArrayList();
        for (VoyageCalendarDay voyageCalendarDay : voyageCalendarDays) {
            setVoyageDayType(voyageCalendarDay);
            arrayListNewArrayList.addAll(buildVoyageDayDestinationInfoTopicList(voyageCalendarDay));
            arrayListNewArrayList2.addAll(buildVoyageDaySpotlightTopicList(voyageCalendarDay));
            arrayListNewArrayList3.addAll(buildVoyageDayPortTipsTopicList(voyageCalendarDay));
        }
        deleteVoyageDays();
        insertVoyageDays(voyageCalendarDays);
        deleteDestinationInfoTopics();
        insertDestinationInfoTopics(arrayListNewArrayList);
        deleteSpotlightTopics();
        insertSpotlightTopics(arrayListNewArrayList2);
        deletePortTipsTopics();
        insertPortTipsTopics(arrayListNewArrayList3);
    }

    public void updatePorts(List<Port> ports) {
        if (ports == null) {
            return;
        }
        deletePorts();
        insertPorts(ports);
    }

    public void updateArticles(List<Article> articles) {
        if (articles == null) {
            return;
        }
        deleteArticles();
        insertArticles(articles);
    }

    public void updateHelpCenterTopics(List<String> helpCenterTopics) {
        if (helpCenterTopics == null) {
            return;
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        int i = 0;
        while (i < helpCenterTopics.size()) {
            HelpCenterTopic helpCenterTopic = new HelpCenterTopic();
            helpCenterTopic.setArticleId(helpCenterTopics.get(i));
            i++;
            helpCenterTopic.setSortOrder(i);
            arrayListNewArrayList.add(helpCenterTopic);
        }
        deleteHelpCenterTopics();
        insertHelpCenterTopics(arrayListNewArrayList);
    }

    public void updateShipTipsTopics(List<String> shipTipsTopics) {
        if (shipTipsTopics == null) {
            return;
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        int i = 0;
        while (i < shipTipsTopics.size()) {
            ShipTipsTopic shipTipsTopic = new ShipTipsTopic();
            shipTipsTopic.setArticleId(shipTipsTopics.get(i));
            i++;
            shipTipsTopic.setSortOrder(i);
            arrayListNewArrayList.add(shipTipsTopic);
        }
        deleteShipTipsTopics();
        insertShipTipsTopics(arrayListNewArrayList);
    }

    private void setVoyageDayType(VoyageCalendarDay voyageCalendarDay) {
        boolean zIsEmpty = TextUtils.isEmpty(voyageCalendarDay.getAllAboardTimeStr());
        boolean zIsEmpty2 = TextUtils.isEmpty(voyageCalendarDay.getAllAshoreTimeStr());
        if (zIsEmpty) {
            if (!zIsEmpty2) {
                voyageCalendarDay.setDebarkationDay(true);
                return;
            } else {
                voyageCalendarDay.setSeaDay(true);
                return;
            }
        }
        if (!zIsEmpty2) {
            voyageCalendarDay.setPortDay(true);
        } else {
            voyageCalendarDay.setEmbarkationDay(true);
        }
    }

    private List<DestinationInfoTopic> buildVoyageDayDestinationInfoTopicList(VoyageCalendarDay voyageCalendarDay) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        List<String> destinationInfoTopicList = voyageCalendarDay.getDestinationInfoTopicList();
        if (destinationInfoTopicList != null) {
            int i = 0;
            while (i < destinationInfoTopicList.size()) {
                DestinationInfoTopic destinationInfoTopic = new DestinationInfoTopic();
                destinationInfoTopic.setVoyageDayId(voyageCalendarDay.getId());
                destinationInfoTopic.setArticleId(destinationInfoTopicList.get(i));
                i++;
                destinationInfoTopic.setSortOrder(i);
                arrayListNewArrayList.add(destinationInfoTopic);
            }
        }
        return arrayListNewArrayList;
    }

    private List<SpotlightTopic> buildVoyageDaySpotlightTopicList(VoyageCalendarDay voyageCalendarDay) {
        List<SpotlightTopic> spotlightTopics = voyageCalendarDay.getSpotlightTopics();
        if (spotlightTopics != null) {
            for (SpotlightTopic spotlightTopic : spotlightTopics) {
                spotlightTopic.setVoyageDayId(voyageCalendarDay.getId());
                spotlightTopic.setVoyageDayDateStr(voyageCalendarDay.getDateStr());
            }
            return spotlightTopics;
        }
        return Lists.newArrayList();
    }

    private List<PortTipsTopic> buildVoyageDayPortTipsTopicList(VoyageCalendarDay voyageCalendarDay) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        List<String> portTipsTopicList = voyageCalendarDay.getPortTipsTopicList();
        if (portTipsTopicList != null) {
            int i = 0;
            while (i < portTipsTopicList.size()) {
                PortTipsTopic portTipsTopic = new PortTipsTopic();
                portTipsTopic.setVoyageDayId(voyageCalendarDay.getId());
                portTipsTopic.setArticleId(portTipsTopicList.get(i));
                i++;
                portTipsTopic.setSortOrder(i);
                arrayListNewArrayList.add(portTipsTopic);
            }
        }
        return arrayListNewArrayList;
    }
}
