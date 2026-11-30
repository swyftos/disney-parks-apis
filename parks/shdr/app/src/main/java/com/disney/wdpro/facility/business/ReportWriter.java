package com.disney.wdpro.facility.business;

import android.content.Context;
import android.text.format.DateFormat;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ReportWriter {
    private static final String LINE_SEP = System.getProperty("line.separator");
    private Context context;
    private String prefixName;
    private File reportFile;
    private boolean reportFileReady = initFile();

    public ReportWriter(Context context, String str) {
        this.context = context;
        this.prefixName = str;
    }

    private boolean initFile() {
        File file = new File(this.context.getExternalCacheDir(), "sync_report_" + this.prefixName + ".txt");
        this.reportFile = file;
        if (file.exists()) {
            this.reportFile.delete();
        }
        try {
            this.reportFile.createNewFile();
        } catch (IOException unused) {
            this.reportFile = null;
        }
        File file2 = this.reportFile;
        if (file2 == null || !file2.canWrite()) {
            return false;
        }
        Date date = new Date();
        writeLine(this.prefixName + " REPORT START " + DateFormat.getMediumDateFormat(this.context).format(date) + " " + DateFormat.getTimeFormat(this.context).format(date));
        writeLine("------------------------------------------------------------------- ");
        writeLine(" ");
        this.reportFile.getAbsolutePath();
        return true;
    }

    public File getReportFile() {
        return this.reportFile;
    }

    public boolean isReportFileReady() {
        return this.reportFileReady;
    }

    public void writeLine(String str) {
        File file = this.reportFile;
        if (file != null && file.exists() && this.reportFile.canWrite()) {
            synchronized (this) {
                try {
                    Files.append(str + LINE_SEP, this.reportFile, Charset.defaultCharset());
                } catch (IOException unused) {
                }
            }
        }
    }

    public void writeLine(String... strArr) {
        for (String str : strArr) {
            writeLine(str);
        }
    }
}
