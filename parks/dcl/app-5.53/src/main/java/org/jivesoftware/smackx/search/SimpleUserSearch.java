package org.jivesoftware.smackx.search;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.xdata.FormField;
import org.jivesoftware.smackx.xdata.packet.DataForm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
class SimpleUserSearch extends IQ {
    public static final String ELEMENT = "query";
    public static final String NAMESPACE = "jabber:iq:search";
    private ReportedData data;
    private DataForm form;

    SimpleUserSearch() {
        super("query", "jabber:iq:search");
    }

    public void setForm(DataForm dataForm) {
        this.form = dataForm;
    }

    public ReportedData getReportedData() {
        return this.data;
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.rightAngleBracket();
        iQChildElementXmlStringBuilder.append((CharSequence) getItemsToSearch());
        return iQChildElementXmlStringBuilder;
    }

    private String getItemsToSearch() {
        StringBuilder sb = new StringBuilder();
        if (this.form == null) {
            this.form = DataForm.from(this);
        }
        DataForm dataForm = this.form;
        if (dataForm == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        for (FormField formField : dataForm.getFields()) {
            String fieldName = formField.getFieldName();
            String singleValue = getSingleValue(formField);
            if (singleValue.trim().length() > 0) {
                sb.append(Typography.less);
                sb.append(fieldName);
                sb.append(Typography.greater);
                sb.append(singleValue);
                sb.append("</");
                sb.append(fieldName);
                sb.append(Typography.greater);
            }
        }
        return sb.toString();
    }

    private static String getSingleValue(FormField formField) {
        List<String> valuesAsString = formField.getValuesAsString();
        if (valuesAsString.isEmpty()) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return valuesAsString.get(0);
    }

    protected void parseItems(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ReportedData reportedData = new ReportedData();
        reportedData.addColumn(new ReportedData.Column("JID", "jid", FormField.Type.text_single));
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (!z) {
            if (xmlPullParser.getAttributeCount() > 0) {
                String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "jid");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(attributeValue);
                arrayList.add(new ReportedData.Field("jid", arrayList2));
            }
            XmlPullParser.Event next = xmlPullParser.next();
            XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
            if (next == event && xmlPullParser.getName().equals("item")) {
                arrayList = new ArrayList();
            } else {
                XmlPullParser.Event event2 = XmlPullParser.Event.END_ELEMENT;
                if (next == event2 && xmlPullParser.getName().equals("item")) {
                    reportedData.addRow(new ReportedData.Row(arrayList));
                } else if (next == event) {
                    String name = xmlPullParser.getName();
                    String strNextText = xmlPullParser.nextText();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(strNextText);
                    arrayList.add(new ReportedData.Field(name, arrayList3));
                    Iterator<ReportedData.Column> it = reportedData.getColumns().iterator();
                    do {
                        if (!it.hasNext()) {
                            reportedData.addColumn(new ReportedData.Column(name, name, FormField.Type.text_single));
                            break;
                        }
                    } while (!it.next().getVariable().equals(name));
                } else if (next == event2 && xmlPullParser.getName().equals("query")) {
                    z = true;
                }
            }
        }
        this.data = reportedData;
    }
}
