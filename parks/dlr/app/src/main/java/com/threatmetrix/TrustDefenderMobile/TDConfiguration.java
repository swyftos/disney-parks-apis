package com.threatmetrix.TrustDefenderMobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class TDConfiguration {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.TDConfiguration";
    public int options = 0;
    public String w = Utils.Str.EMPTY_STRING;
    public final ArrayList<String> jb_paths = new ArrayList<>();
    public final ArrayList<URI> ex_paths = new ArrayList<>();

    TDConfiguration() {
    }

    private boolean parseEX(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        String name = Utils.Str.EMPTY_STRING;
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next == 4 && name != null && name.equals("E")) {
                        try {
                            this.ex_paths.add(new URI(xmlPullParser.getText()));
                        } catch (URISyntaxException e) {
                            LogInstrumentation.e(TAG, "Failed to parse E into URI", e);
                        }
                    }
                } else if (xmlPullParser.getName().equals("EX")) {
                    return true;
                }
            }
            next = xmlPullParser.next();
        }
        return false;
    }

    private boolean parsePS(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        String name = Utils.Str.EMPTY_STRING;
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next == 4 && name != null && name.equals("P")) {
                        this.jb_paths.add(xmlPullParser.getText());
                    }
                } else if (xmlPullParser.getName().equals("PS")) {
                    return true;
                }
            }
            next = xmlPullParser.next();
        }
        return false;
    }

    public final boolean isUsable() {
        String str = this.w;
        return (str == null || str.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    public final boolean parseConfigFromStream(InputStream inputStream) {
        boolean z;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new InputStreamReader(inputStream));
            z = false;
            String name = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        name = null;
                    } else if (eventType == 4 && name != null) {
                        if (name.equals("w")) {
                            this.w = xmlPullParserNewPullParser.getText();
                        } else if (name.equals("O")) {
                            this.options = Integer.valueOf(xmlPullParserNewPullParser.getText()).intValue();
                        } else {
                            z = true;
                        }
                    }
                } else if (xmlPullParserNewPullParser.getName().equals("PS")) {
                    if (!parsePS(xmlPullParserNewPullParser)) {
                        z = true;
                    }
                } else if (!xmlPullParserNewPullParser.getName().equals("EX")) {
                    name = xmlPullParserNewPullParser.getName();
                } else if (!parseEX(xmlPullParserNewPullParser)) {
                    z = true;
                }
            }
        } catch (IOException e) {
            LogInstrumentation.e(TAG, "IO Error", e);
            z = false;
        } catch (XmlPullParserException e2) {
            LogInstrumentation.e(TAG, "XML Parse Error", e2);
            z = false;
        }
        return !z;
    }
}
