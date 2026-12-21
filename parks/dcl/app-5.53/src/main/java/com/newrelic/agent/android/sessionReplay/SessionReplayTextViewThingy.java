package com.newrelic.agent.android.sessionReplay;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.widget.TextView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayTextViewThingy implements SessionReplayViewThingyInterface {
    private String fontFamily;
    private String fontName;
    private float fontSize;
    private String labelText;
    protected SessionReplayConfiguration sessionReplayConfiguration;
    protected SessionReplayLocalConfiguration sessionReplayLocalConfiguration;
    private String textAlign;
    private String textColor;
    private ViewDetails viewDetails;
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    public boolean shouldRecordSubviews = false;

    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    public SessionReplayTextViewThingy(ViewDetails viewDetails, TextView textView, AgentConfiguration agentConfiguration) {
        boolean zIsMaskUserInputText;
        this.sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        this.sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        this.viewDetails = viewDetails;
        String string = textView.getText() != null ? textView.getText().toString() : "";
        int inputType = textView.getInputType();
        if ((inputType & 128) == 0 && (inputType & 144) == 0 && (inputType & 224) == 0 && (inputType & 16) == 0) {
            zIsMaskUserInputText = inputType != 0 ? this.sessionReplayConfiguration.isMaskUserInputText() : this.sessionReplayConfiguration.isMaskApplicationText();
        } else {
            zIsMaskUserInputText = true;
        }
        this.labelText = getMaskedTextIfNeeded(textView, string, zIsMaskUserInputText);
        this.fontSize = textView.getTextSize() / textView.getContext().getResources().getDisplayMetrics().density;
        Typeface typeface = textView.getTypeface();
        this.fontName = Bus.DEFAULT_IDENTIFIER;
        this.fontFamily = getFontFamily(typeface);
        this.textAlign = resolveAlignmentFromGravity(textView);
        int textAlignment = textView.getTextAlignment();
        if (textAlignment == 2) {
            this.textAlign = "left";
        } else if (textAlignment == 3) {
            this.textAlign = "right";
        } else if (textAlignment == 4) {
            this.textAlign = "center";
        } else if (textAlignment == 5) {
            this.textAlign = "left";
        } else if (textAlignment == 6) {
            this.textAlign = "right";
        }
        this.textColor = Integer.toHexString(textView.getCurrentTextColor()).substring(2);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    public String getLabelText() {
        return this.labelText;
    }

    public float getFontSize() {
        return this.fontSize;
    }

    public String getFontName() {
        return this.fontName;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public String getTextColor() {
        return this.textColor;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        sb.append("");
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateTextCss(sb);
        return sb.toString();
    }

    private void generateTextCss(StringBuilder sb) {
        sb.append("white-space: pre-wrap;");
        sb.append("");
        sb.append("word-wrap: break-word;");
        sb.append(" ");
        sb.append("font-size: ");
        sb.append(String.format("%.2f", Float.valueOf(this.fontSize)));
        sb.append("px; ");
        sb.append(this.fontFamily);
        sb.append("; ");
        sb.append("color: #");
        sb.append(this.textColor);
        sb.append("; ");
        sb.append("text-align: ");
        sb.append(this.textAlign);
        sb.append("; ");
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, Collections.singletonList(new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId())));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayTextViewThingy)) {
            return null;
        }
        HashMap map = new HashMap();
        if (!this.viewDetails.frame.equals(sessionReplayViewThingyInterface.getViewDetails().frame)) {
            map.put("left", sessionReplayViewThingyInterface.getViewDetails().frame.left + "px");
            map.put("top", sessionReplayViewThingyInterface.getViewDetails().frame.top + "px");
            map.put(OTUXParamsKeys.OT_UX_WIDTH, sessionReplayViewThingyInterface.getViewDetails().frame.width() + "px");
            map.put(OTUXParamsKeys.OT_UX_HEIGHT, sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
            map.put("line-height", sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
        }
        if (this.viewDetails.backgroundColor != null && sessionReplayViewThingyInterface.getViewDetails().backgroundColor != null) {
            if (!this.viewDetails.backgroundColor.equals(sessionReplayViewThingyInterface.getViewDetails().backgroundColor)) {
                map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
            }
        } else if (sessionReplayViewThingyInterface.getViewDetails().backgroundColor != null) {
            map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
        }
        if (this.textColor != null) {
            String textColor = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).getTextColor();
            if (!this.textColor.equals(textColor)) {
                map.put("color", '#' + textColor);
            }
        }
        if (this.fontFamily != null) {
            String fontFamily = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).getFontFamily();
            if (!this.fontFamily.equals(fontFamily)) {
                map.put("font-family", fontFamily);
            }
        }
        String str = this.textAlign;
        if (str != null) {
            String str2 = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).textAlign;
            if (!str.equals(str2)) {
                map.put("text-align", str2);
            }
        }
        SessionReplayTextViewThingy sessionReplayTextViewThingy = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
        if (this.fontSize != sessionReplayTextViewThingy.getFontSize()) {
            map.put("font-size", String.format("%.2fpx", Float.valueOf(sessionReplayTextViewThingy.getFontSize())));
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        if (!this.labelText.equals(sessionReplayTextViewThingy.getLabelText())) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, sessionReplayTextViewThingy.getLabelText()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put("style", generateInlineCss());
        RRWebTextNode rRWebTextNode = new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i, null, rRWebElementNode);
        RRWebMutationData.AddRecord addRecord2 = new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, rRWebTextNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        arrayList.add(addRecord2);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    private String getFontFamily(Typeface typeface) {
        if (typeface == null) {
            return "font-weight: normal; font-style: normal;";
        }
        StringBuilder sb = new StringBuilder();
        if (typeface.equals(Typeface.MONOSPACE)) {
            sb.append("font-family: monospace;");
        } else if (typeface.equals(Typeface.SERIF)) {
            sb.append("font-family: serif;");
        } else {
            sb.append("font-family: sans-serif;");
        }
        int style = typeface.getStyle();
        if ((style & 1) != 0) {
            sb.append(" font-weight: bold;");
        }
        if ((style & 2) != 0) {
            sb.append(" font-style: italic;");
        }
        return sb.toString();
    }

    private String resolveAlignmentFromGravity(TextView textView) {
        int gravity = textView.getGravity() & 7;
        if (gravity == 1) {
            return "center";
        }
        if (gravity == 5) {
            return "right";
        }
        if (gravity == 17) {
            return "center";
        }
        if (gravity == 8388613) {
            return "right";
        }
        return "left";
    }

    protected String getMaskedTextIfNeeded(TextView textView, String str, boolean z) {
        if (!str.isEmpty()) {
            Object tag = textView.getTag();
            Object tag2 = textView.getTag(R.id.newrelic_privacy);
            boolean z2 = true;
            boolean z3 = Objects.equals(this.sessionReplayConfiguration.getMode(), "custom") && ("nr-unmask".equals(tag) || "nr-unmask".equals(tag2) || ((textView.getTag() != null && (this.sessionReplayConfiguration.shouldUnmaskViewTag(textView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldUnmaskViewTag(textView.getTag().toString()))) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), textView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getUnmaskedViewClasses(), textView)));
            if (!"nr-mask".equals(tag) && !"nr-mask".equals(tag2) && ((textView.getTag() == null || (!this.sessionReplayConfiguration.shouldMaskViewTag(textView.getTag().toString()) && !this.sessionReplayLocalConfiguration.shouldMaskViewTag(textView.getTag().toString()))) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), textView) && !checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getMaskedViewClasses(), textView))) {
                z2 = false;
            }
            if ((z && !z3) || (!z && z2)) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    sb.append('*');
                }
                return sb.toString();
            }
        }
        return str;
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, TextView textView) {
        for (Class<?> superclass = textView.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set != null && set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }
}
