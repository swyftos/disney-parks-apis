package com.disney.cruise.disneycruise.feature.dmuster;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template205;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template300;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template401;
import com.go.disney.disneycruise.common.model.sdui.templates.Template402;
import com.go.disney.disneycruise.common.model.sdui.templates.Template403;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterLandingNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "sections", "", "trackSections", "(Ljava/util/List;)V", "", "type", "sendTrackNewRelicMissingData", "(Ljava/lang/String;)V", "affectedView", "(Ljava/lang/String;Ljava/lang/String;)V", Guest.DATA, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "template38", "trackNewRelic", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;)V", "trackNewRelicLearnMore", "", "timeInMillis", "sendTrackNewRelicAssemblyTime", "(J)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "getOnBoardDclRouter", "()Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMusterLandingNewRelicHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterLandingNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1863#2:165\n1863#2,2:166\n1864#2:168\n*S KotlinDebug\n*F\n+ 1 MusterLandingNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler\n*L\n52#1:165\n93#1:166,2\n52#1:168\n*E\n"})
public final class MusterLandingNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;
    private final OnBoardDclRouter onBoardDclRouter;

    @Inject
    public MusterLandingNewRelicHandler(AppMetricsHelper appMetricsHelper, OnBoardDclRouter onBoardDclRouter) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        this.appMetricsHelper = appMetricsHelper;
        this.onBoardDclRouter = onBoardDclRouter;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    public final void trackNewRelic(String data, Template38 template38) {
        Media media;
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        if (StringsKt.isBlank(data)) {
            sendTrackNewRelicMissingData("musterLanding");
            return;
        }
        if (template38 != null) {
            if (template38.getHeader() != null) {
                Template210 header = template38.getHeader();
                String mediaPath = null;
                if ((header != null ? header.getMedia() : null) == null) {
                    sendTrackNewRelicMissingData("musterLanding.header");
                } else {
                    Template210 header2 = template38.getHeader();
                    if (header2 != null && (media = header2.getMedia()) != null) {
                        mediaPath = media.getMediaPath();
                    }
                    if (mediaPath == null || StringsKt.isBlank(mediaPath)) {
                        sendTrackNewRelicMissingData("musterLanding.header");
                    }
                }
            } else {
                sendTrackNewRelicMissingData("musterLanding.header");
            }
            List sections = template38.getSections();
            if (sections == null || sections.isEmpty()) {
                sendTrackNewRelicMissingData("musterLanding.sections");
            }
            trackSections(template38.getSections());
        }
    }

    public final void trackNewRelicLearnMore(String data, Template38 template38) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        if (StringsKt.isBlank(data)) {
            sendTrackNewRelicMissingData("musterLanding.musterDrillLearnMore", "MusterLandingLearnMoreViewModel");
            return;
        }
        if (template38 != null) {
            List sections = template38.getSections();
            if (sections == null || sections.isEmpty()) {
                sendTrackNewRelicMissingData("musterLanding.musterDrillLearnMore.sections", "MusterLandingLearnMoreViewModel");
            }
        }
    }

    private final void trackSections(List<? extends Template> sections) {
        String value;
        String value2;
        String value3;
        String value4;
        if (sections != null) {
            Iterator<T> it = sections.iterator();
            while (it.hasNext()) {
                Template403 template403 = (Template) it.next();
                if (template403 instanceof Template401) {
                    Template401 template401 = (Template401) template403;
                    String statusText = template401.getStatusText();
                    if (statusText == null || StringsKt.isBlank(statusText)) {
                        sendTrackNewRelicMissingData("musterLanding.sections.statusText");
                    }
                    String statusIcon = template401.getStatusIcon();
                    if (statusIcon == null || StringsKt.isBlank(statusIcon)) {
                        sendTrackNewRelicMissingData("musterLanding.sections.statusIcon");
                    }
                    String statusIconColor = template401.getStatusIconColor();
                    if (statusIconColor == null || StringsKt.isBlank(statusIconColor)) {
                        sendTrackNewRelicMissingData("musterLanding.sections.statusIconColor");
                    }
                    String description = template401.getDescription();
                    if (description == null || StringsKt.isBlank(description)) {
                        sendTrackNewRelicMissingData("musterLanding.sections.description");
                    }
                } else {
                    String str = "";
                    if (template403 instanceof Template402) {
                        Template402 template402 = (Template402) template403;
                        String stationCode = template402.getStationCode();
                        if (stationCode == null || StringsKt.isBlank(stationCode)) {
                            sendTrackNewRelicMissingData("musterLanding.sections.stationCode");
                        }
                        if (template402.getAction() == null) {
                            sendTrackNewRelicMissingData("musterLanding.sections.action");
                        } else {
                            Template414 action = template402.getAction();
                            String type = action != null ? action.getType() : null;
                            if (type == null || StringsKt.isBlank(type)) {
                                sendTrackNewRelicMissingData("musterLanding.sections.action.type");
                            }
                            OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
                            Template414 action2 = template402.getAction();
                            if (action2 != null && (value2 = action2.getValue()) != null) {
                                str = value2;
                            }
                            Uri uri = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            NavigationEntry navigationEntry = onBoardDclRouter.getNavigationEntry(uri);
                            Template414 action3 = template402.getAction();
                            value = action3 != null ? action3.getValue() : null;
                            if (value == null || StringsKt.isBlank(value) || navigationEntry == null) {
                                sendTrackNewRelicMissingData("musterLanding.sections.action.value");
                            }
                        }
                        String description2 = template402.getDescription();
                        if (description2 == null || StringsKt.isBlank(description2)) {
                            sendTrackNewRelicMissingData("musterLanding.sections.description");
                        }
                    } else if (template403 instanceof Template205) {
                        Template205 template205 = (Template205) template403;
                        List buttons = template205.getButtons();
                        if (buttons == null || buttons.isEmpty()) {
                            sendTrackNewRelicMissingData("musterLanding.sections.buttons");
                        }
                        List<Template203> buttons2 = template205.getButtons();
                        if (buttons2 != null) {
                            for (Template203 template203 : buttons2) {
                                String label = template203.getLabel();
                                if (label == null || StringsKt.isBlank(label)) {
                                    sendTrackNewRelicMissingData("musterLanding.sections.buttons.label");
                                }
                                if (template203.getAction() == null) {
                                    sendTrackNewRelicMissingData("musterLanding.sections.buttons.action");
                                } else {
                                    Template414 action4 = template203.getAction();
                                    String type2 = action4 != null ? action4.getType() : null;
                                    if (type2 == null || StringsKt.isBlank(type2)) {
                                        sendTrackNewRelicMissingData("musterLanding.sections.buttons.action.type");
                                    }
                                    OnBoardDclRouter onBoardDclRouter2 = this.onBoardDclRouter;
                                    Template414 action5 = template203.getAction();
                                    if (action5 == null || (value3 = action5.getValue()) == null) {
                                        value3 = "";
                                    }
                                    Uri uri2 = Uri.parse(value3);
                                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                                    NavigationEntry navigationEntry2 = onBoardDclRouter2.getNavigationEntry(uri2);
                                    Template414 action6 = template203.getAction();
                                    String value5 = action6 != null ? action6.getValue() : null;
                                    if (value5 == null || StringsKt.isBlank(value5) || navigationEntry2 == null) {
                                        sendTrackNewRelicMissingData("musterLanding.sections.buttons.action.value");
                                    }
                                }
                            }
                        }
                    } else if (template403 instanceof Template300) {
                        trackSections(((Template300) template403).getItems());
                    } else if (template403 instanceof Template403) {
                        Template403 template404 = template403;
                        if (template404.getMedia() == null) {
                            sendTrackNewRelicMissingData("musterLanding.sections.media");
                        }
                        Media media = template404.getMedia();
                        String mediaType = media != null ? media.getMediaType() : null;
                        if (mediaType == null || StringsKt.isBlank(mediaType)) {
                            sendTrackNewRelicMissingData("musterLanding.sections.media.mediaType");
                        }
                        Media media2 = template404.getMedia();
                        String mediaPath = media2 != null ? media2.getMediaPath() : null;
                        if (mediaPath == null || StringsKt.isBlank(mediaPath)) {
                            sendTrackNewRelicMissingData("musterLanding.sections.media.mediaPath");
                        }
                        Media media3 = template404.getMedia();
                        String previewPath = media3 != null ? media3.getPreviewPath() : null;
                        if (previewPath == null || StringsKt.isBlank(previewPath)) {
                            sendTrackNewRelicMissingData("musterLanding.sections.media.previewPath");
                        }
                        if (template404.getAction() == null) {
                            sendTrackNewRelicMissingData("musterLanding.sections.media.action");
                        } else {
                            Template414 action7 = template404.getAction();
                            String type3 = action7 != null ? action7.getType() : null;
                            if (type3 == null || StringsKt.isBlank(type3)) {
                                sendTrackNewRelicMissingData("musterLanding.sections.media.action.type");
                            }
                            OnBoardDclRouter onBoardDclRouter3 = this.onBoardDclRouter;
                            Template414 action8 = template404.getAction();
                            if (action8 != null && (value4 = action8.getValue()) != null) {
                                str = value4;
                            }
                            Uri uri3 = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                            NavigationEntry navigationEntry3 = onBoardDclRouter3.getNavigationEntry(uri3);
                            Template414 action9 = template404.getAction();
                            value = action9 != null ? action9.getValue() : null;
                            if (value == null || StringsKt.isBlank(value) || navigationEntry3 == null) {
                                sendTrackNewRelicMissingData("musterLanding.sections.media.action.value");
                            }
                        }
                    }
                }
            }
        }
    }

    private final void sendTrackNewRelicMissingData(String type) {
        sendTrackNewRelicMissingData(type, "MusterLandingViewModel");
    }

    private final void sendTrackNewRelicMissingData(String type, String affectedView) {
        HashMap map = new HashMap();
        map.put("typeValue", type);
        map.put("affectedView", affectedView);
        map.put("errorDescription", "missing.required.parameters");
        this.appMetricsHelper.recordCustomEvent("AssemblyDrillEvent", "FlowError", map);
    }

    public final void sendTrackNewRelicAssemblyTime(long timeInMillis) {
        HashMap map = new HashMap();
        map.put("typeValue", String.valueOf(timeInMillis));
        this.appMetricsHelper.recordCustomEvent("AssemblyDrillEvent", "GetAssemblyTime", map);
    }
}
