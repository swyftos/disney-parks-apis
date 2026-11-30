package com.newrelic.agent.android.payload;

import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.util.Streams;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class FileBackedPayload extends Payload {
    boolean isCompressed;

    public FileBackedPayload(File file) {
        super(file.getAbsolutePath().getBytes(StandardCharsets.UTF_8));
        this.isCompressed = false;
        this.uuid = file.getAbsolutePath();
        if (file.exists()) {
            this.timestamp = file.lastModified();
            this.isPersistable = file.canWrite();
            this.isCompressed = isCompressed(file);
        }
    }

    @Override // com.newrelic.agent.android.payload.Payload
    public byte[] getBytes() {
        try {
            File filePayloadFile = payloadFile();
            if (filePayloadFile.exists()) {
                return Streams.readAllBytes(filePayloadFile);
            }
        } catch (IOException e) {
            AgentLogManager.getAgentLog().error("FileBackedPayload: failed to read payload. " + String.valueOf(e));
        }
        return "".getBytes(StandardCharsets.UTF_8);
    }

    protected File payloadFile() {
        return new File(this.uuid);
    }

    @Override // com.newrelic.agent.android.payload.Payload
    public void putBytes(byte[] bArr) {
        if (isPersisted()) {
            try {
                BufferedWriter bufferedWriterNewBufferedFileWriter = Streams.newBufferedFileWriter(payloadFile());
                try {
                    bufferedWriterNewBufferedFileWriter.write(new String(bArr, StandardCharsets.UTF_8));
                    bufferedWriterNewBufferedFileWriter.flush();
                    if (bufferedWriterNewBufferedFileWriter != null) {
                        bufferedWriterNewBufferedFileWriter.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (bufferedWriterNewBufferedFileWriter != null) {
                        try {
                            bufferedWriterNewBufferedFileWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                AgentLogManager.getAgentLog().error("FileBackedPayload: failed to write payload to backing file." + String.valueOf(e));
                return;
            }
        }
        super.putBytes(bArr);
    }

    @Override // com.newrelic.agent.android.payload.Payload
    public long getTimestamp() {
        return payloadFile().lastModified();
    }

    @Override // com.newrelic.agent.android.payload.Payload
    public void setPersisted(boolean z) {
        if (z) {
            return;
        }
        payloadFile().delete();
    }

    @Override // com.newrelic.agent.android.payload.Payload
    public long size() {
        File filePayloadFile = payloadFile();
        if (filePayloadFile.exists()) {
            return filePayloadFile.length();
        }
        return 0L;
    }

    public File compress(boolean z) throws IOException {
        return compress(payloadFile(), z);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    public File compress(File file, boolean z) throws IOException {
        File file2 = new File(file.getAbsolutePath() + ".gz");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream, 65536, true);
                try {
                    Streams.copy(fileInputStream, gZIPOutputStream);
                    gZIPOutputStream.flush();
                    if (z && file.delete()) {
                        this.isCompressed = true;
                        if (!file2.renameTo(file)) {
                            file = file2;
                        }
                    } else {
                        file = file2;
                    }
                    gZIPOutputStream.close();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return file;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                fileInputStream.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    public boolean isCompressed() {
        return this.isCompressed;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static boolean isCompressed(File file) {
        boolean z;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[10];
                fileInputStream.read(bArr, 0, 9);
                if (bArr[0] == 31) {
                    z = bArr[1] == -117;
                }
                fileInputStream.close();
                return z;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            AgentLogManager.getAgentLog().error("FileBackedPayload: isCompressed() - " + String.valueOf(e));
            return false;
        }
    }
}
