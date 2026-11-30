package com.newrelic.agent.android.sessionReplay;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.internal.TextViewUtil;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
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

    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    public SessionReplayTextViewThingy(ViewDetails viewDetails, TextView textView, AgentConfiguration agentConfiguration) {
        this.sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        this.sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        this.viewDetails = viewDetails;
        String string = textView.getText() != null ? textView.getText().toString() : "";
        int inputType = textView.getInputType() & 4080;
        this.labelText = getMaskedTextIfNeeded(textView, string, (inputType == 128 || inputType == 144 || inputType == 224 || inputType == 16) ? true : textView instanceof EditText ? this.sessionReplayConfiguration.isMaskUserInputText() : this.sessionReplayConfiguration.isMaskApplicationText());
        this.fontSize = textView.getTextSize() / textView.getContext().getResources().getDisplayMetrics().density;
        Typeface typeface = textView.getTypeface();
        this.fontName = "default";
        this.fontFamily = getFontFamily(typeface);
        this.textAlign = resolveAlignmentFromGravity(textView);
        int textAlignment = textView.getTextAlignment();
        if (textAlignment == 2) {
            this.textAlign = "left";
        } else if (textAlignment == 3) {
            this.textAlign = ComposeSessionReplayConstants.CSS.RIGHT;
        } else if (textAlignment == 4) {
            this.textAlign = ComposeSessionReplayConstants.CSS.CENTER;
        } else if (textAlignment == 5) {
            this.textAlign = "left";
        } else if (textAlignment == 6) {
            this.textAlign = ComposeSessionReplayConstants.CSS.RIGHT;
        }
        this.textColor = TextViewUtil.colorToRgbHex(TextViewUtil.getTextColor(textView));
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, TextView textView) {
        for (Class<?> superclass = textView.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set != null && set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    private void generateTextCss(StringBuilder sb) {
        sb.append("white-space: pre-wrap;overflow: hidden;text-overflow: ellipsis;");
        sb.append("");
        sb.append("font-size: ");
        sb.append(String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(this.fontSize)));
        sb.append("px; ");
        String str = this.fontFamily;
        if (str != null) {
            sb.append(str);
            sb.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        }
        sb.append("color: #");
        String str2 = this.textColor;
        if (str2 == null) {
            str2 = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
        }
        sb.append(str2);
        sb.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        sb.append("text-align: ");
        String str3 = this.textAlign;
        if (str3 == null) {
            str3 = "left";
        }
        sb.append(str3);
        sb.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
    }

    private String resolveAlignmentFromGravity(TextView textView) {
        int gravity = textView.getGravity() & 7;
        if (gravity == 1) {
            return ComposeSessionReplayConstants.CSS.CENTER;
        }
        if (gravity == 5) {
            return ComposeSessionReplayConstants.CSS.RIGHT;
        }
        if (gravity != 17) {
            return gravity != 8388613 ? "left" : ComposeSessionReplayConstants.CSS.RIGHT;
        }
        return ComposeSessionReplayConstants.CSS.CENTER;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        RRWebTextNode rRWebTextNode = new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i, null, rRWebElementNode);
        RRWebMutationData.AddRecord addRecord2 = new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, rRWebTextNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        arrayList.add(addRecord2);
        return arrayList;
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
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        String str;
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayTextViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        ViewDetails viewDetails = (ViewDetails) sessionReplayViewThingyInterface.getViewDetails();
        if (!this.viewDetails.frame.equals(viewDetails.frame)) {
            map.put("left", viewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, viewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, viewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        String str2 = this.viewDetails.backgroundColor;
        if (str2 == null || (str = viewDetails.backgroundColor) == null) {
            String str3 = viewDetails.backgroundColor;
            if (str3 != null) {
                map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str3);
            }
        } else if (!str2.equals(str)) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, viewDetails.backgroundColor);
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
                map.put(ComposeSessionReplayConstants.CSS.FONT_FAMILY, fontFamily);
            }
        }
        String str4 = this.textAlign;
        if (str4 != null) {
            String str5 = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).textAlign;
            if (!str4.equals(str5)) {
                map.put(ComposeSessionReplayConstants.CSS.TEXT_ALIGN, str5);
            }
        }
        SessionReplayTextViewThingy sessionReplayTextViewThingy = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
        if (this.fontSize != sessionReplayTextViewThingy.getFontSize()) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_SIZE, String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, Float.valueOf(sessionReplayTextViewThingy.getFontSize())));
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
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(Constants.WHITE_SPACE_STRING);
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList(Collections.singletonList(new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId()))));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public String getFontName() {
        return this.fontName;
    }

    public float getFontSize() {
        return this.fontSize;
    }

    public String getLabelText() {
        return this.labelText;
    }

    protected String getMaskedTextIfNeeded(TextView textView, String str, boolean z) {
        if (!str.isEmpty()) {
            Object tag = textView.getTag();
            Object tag2 = textView.getTag(R.id.newrelic_privacy);
            boolean z2 = true;
            boolean z3 = Objects.equals(this.sessionReplayConfiguration.getMode(), ComposeSessionReplayConstants.Modes.CUSTOM) && (ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2) || ((textView.getTag() != null && (this.sessionReplayConfiguration.shouldUnmaskViewTag(textView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldUnmaskViewTag(textView.getTag().toString()))) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), textView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getUnmaskedViewClasses(), textView)));
            if (!ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag) && !ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2) && ((textView.getTag() == null || (!this.sessionReplayConfiguration.shouldMaskViewTag(textView.getTag().toString()) && !this.sessionReplayLocalConfiguration.shouldMaskViewTag(textView.getTag().toString()))) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), textView) && !checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getMaskedViewClasses(), textView))) {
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

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    public String getTextColor() {
        return this.textColor;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplayTextViewThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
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

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }
}
