package org.apache.tika.embedder;

import ao0.g;
import eo0.f;
import j$.util.Collection;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntFunction;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.external.ExternalParser;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class ExternalEmbedder implements Embedder {
    public static final String METADATA_COMMAND_ARGUMENTS_SERIALIZED_TOKEN = "${METADATA_SERIALIZED}";
    public static final String METADATA_COMMAND_ARGUMENTS_TOKEN = "${METADATA}";
    private static final long serialVersionUID = -2828829275642475697L;
    private final TemporaryResources tmp = new TemporaryResources();
    private Set<MediaType> supportedEmbedTypes = Collections.EMPTY_SET;
    private Map<Property, String[]> metadataCommandArguments = null;
    private String[] command = {"sed", "-e", "$a\\\n${METADATA_SERIALIZED}", ExternalParser.INPUT_FILE_TOKEN};
    private String commandAssignmentOperator = "=";
    private String commandAssignmentDelimeter = ", ";
    private String commandAppendOperator = "=";
    private boolean quoteAssignmentValues = false;

    public static /* synthetic */ void a(InputStream inputStream, OutputStream outputStream) {
        try {
            g.o(inputStream, outputStream);
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public static /* synthetic */ String[] b(int i) {
        return new String[i];
    }

    public static /* synthetic */ String[] c(int i) {
        return new String[i];
    }

    public static boolean check(String str, int... iArr) {
        return check(new String[]{str}, iArr);
    }

    private void multiThreadedStreamCopy(final InputStream inputStream, final OutputStream outputStream) {
        new Thread(new Runnable() { // from class: org.apache.tika.embedder.a
            @Override // java.lang.Runnable
            public final void run() {
                ExternalEmbedder.a(inputStream, outputStream);
            }
        }).start();
    }

    private void sendInputStreamToStdIn(InputStream inputStream, Process process) {
        multiThreadedStreamCopy(inputStream, process.getOutputStream());
    }

    private void sendStdErrToOutputStream(Process process, OutputStream outputStream) {
        multiThreadedStreamCopy(process.getErrorStream(), outputStream);
    }

    private void sendStdOutToOutputStream(Process process, OutputStream outputStream) {
        try {
            g.o(process.getInputStream(), outputStream);
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    protected static String serializeMetadata(List<String> list) {
        return list != null ? Arrays.toString(list.toArray()) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.io.InputStream] */
    @Override // org.apache.tika.embedder.Embedder
    public void embed(Metadata metadata, InputStream inputStream, OutputStream outputStream, ParseContext parseContext) throws TikaException, IOException {
        Map<Property, String[]> map = this.metadataCommandArguments;
        boolean z = (map == null || map.isEmpty()) ? false : true;
        TikaInputStream tikaInputStream = TikaInputStream.get(inputStream);
        File file = null;
        List<String> commandMetadataSegments = z ? getCommandMetadataSegments(metadata) : null;
        String[] strArr = this.command;
        ArrayList<String> arrayList = new ArrayList();
        int length = strArr.length;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = true;
        while (i < length) {
            String strReplace = strArr[i];
            boolean z6 = z;
            if (strReplace.contains(ExternalParser.INPUT_FILE_TOKEN)) {
                strReplace = strReplace.replace(ExternalParser.INPUT_FILE_TOKEN, tikaInputStream.getFile().toString());
                z4 = false;
            }
            if (strReplace.contains(ExternalParser.OUTPUT_FILE_TOKEN)) {
                File fileCreateTemporaryFile = this.tmp.createTemporaryFile();
                strReplace = strReplace.replace(ExternalParser.OUTPUT_FILE_TOKEN, fileCreateTemporaryFile.toString());
                z5 = false;
                file = fileCreateTemporaryFile;
            }
            if (strReplace.contains(METADATA_COMMAND_ARGUMENTS_SERIALIZED_TOKEN)) {
                z2 = true;
            }
            if (strReplace.contains(METADATA_COMMAND_ARGUMENTS_TOKEN)) {
                if (z6) {
                    arrayList.addAll(commandMetadataSegments);
                }
                z3 = true;
            } else {
                arrayList.add(strReplace);
            }
            i++;
            z = z6;
            tikaInputStream = tikaInputStream;
        }
        ?? r19 = tikaInputStream;
        if (z) {
            if (z2) {
                int i2 = 0;
                for (String str : arrayList) {
                    if (str.contains(METADATA_COMMAND_ARGUMENTS_SERIALIZED_TOKEN)) {
                        arrayList.set(i2, str.replace(METADATA_COMMAND_ARGUMENTS_SERIALIZED_TOKEN, serializeMetadata(commandMetadataSegments)));
                    }
                    i2++;
                }
            } else if (!z3 && !z2) {
                arrayList.addAll(commandMetadataSegments);
            }
        }
        Process processExec = arrayList.toArray().length == 1 ? Runtime.getRuntime().exec(((String[]) Collection.-EL.toArray(arrayList, new IntFunction() { // from class: org.apache.tika.embedder.b
            @Override // java.util.function.IntFunction
            public final Object apply(int i3) {
                return ExternalEmbedder.c(i3);
            }
        }))[0]) : Runtime.getRuntime().exec((String[]) Collection.-EL.toArray(arrayList, new IntFunction() { // from class: org.apache.tika.embedder.c
            @Override // java.util.function.IntFunction
            public final Object apply(int i3) {
                return ExternalEmbedder.b(i3);
            }
        }));
        f fVarK = f.H().k();
        try {
            sendStdErrToOutputStream(processExec, fVarK);
            if (z4) {
                sendInputStreamToStdIn(inputStream, processExec);
            } else {
                processExec.getOutputStream().close();
            }
            if (z5) {
                sendStdOutToOutputStream(processExec, outputStream);
            } else {
                this.tmp.dispose();
                try {
                    processExec.waitFor();
                } catch (InterruptedException unused) {
                }
                g.o(TikaInputStream.get(file.toPath()), outputStream);
            }
            if (z5) {
                try {
                    processExec.waitFor();
                } catch (InterruptedException | Exception unused2) {
                }
            } else {
                file.delete();
            }
            if (!z4) {
                g.l((InputStream) r19);
            }
            g.m(outputStream);
            g.m(fVarK);
            if (processExec.exitValue() == 0) {
                return;
            }
            throw new TikaException("There was an error executing the command line\nExecutable Command:\n\n" + String.valueOf(arrayList) + "\nExecutable Error:\n\n" + fVarK.q(StandardCharsets.UTF_8.name()));
        } catch (Throwable th) {
            if (z5) {
                try {
                    processExec.waitFor();
                } catch (InterruptedException | Exception unused3) {
                }
            } else {
                file.delete();
            }
            if (!z4) {
                g.l((InputStream) r19);
            }
            g.m(outputStream);
            g.m(fVarK);
            if (processExec.exitValue() == 0) {
                throw th;
            }
            throw new TikaException("There was an error executing the command line\nExecutable Command:\n\n" + String.valueOf(arrayList) + "\nExecutable Error:\n\n" + fVarK.q(StandardCharsets.UTF_8.name()));
        }
    }

    public String[] getCommand() {
        return this.command;
    }

    public String getCommandAppendOperator() {
        return this.commandAppendOperator;
    }

    public String getCommandAssignmentDelimeter() {
        return this.commandAssignmentDelimeter;
    }

    public String getCommandAssignmentOperator() {
        return this.commandAssignmentOperator;
    }

    protected List<String> getCommandMetadataSegments(Metadata metadata) {
        String[] strArr;
        String[] strArr2;
        int i;
        ArrayList arrayList = new ArrayList();
        if (metadata != null && metadata.names() != null) {
            String[] strArrNames = metadata.names();
            int length = strArrNames.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str = strArrNames[i2];
                for (Property property : getMetadataCommandArguments().keySet()) {
                    if (str.equals(property.getName()) && (strArr = getMetadataCommandArguments().get(property)) != null) {
                        int length2 = strArr.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            String str2 = strArr[i3];
                            if (metadata.isMultiValued(str)) {
                                String[] values = metadata.getValues(str);
                                int length3 = values.length;
                                int i4 = 0;
                                while (true) {
                                    strArr2 = strArrNames;
                                    if (i4 >= length3) {
                                        break;
                                    }
                                    String str3 = values[i4];
                                    int i5 = length;
                                    if (this.quoteAssignmentValues) {
                                        str3 = "'" + str3 + "'";
                                    }
                                    arrayList.add(str2 + this.commandAppendOperator + str3);
                                    i4++;
                                    strArrNames = strArr2;
                                    length = i5;
                                }
                                i = length;
                            } else {
                                strArr2 = strArrNames;
                                i = length;
                                String str4 = metadata.get(str);
                                if (this.quoteAssignmentValues) {
                                    str4 = "'" + str4 + "'";
                                }
                                arrayList.add(str2 + this.commandAssignmentOperator + str4);
                            }
                            i3++;
                            strArrNames = strArr2;
                            length = i;
                        }
                    }
                    strArrNames = strArrNames;
                    length = length;
                }
            }
        }
        return arrayList;
    }

    public Map<Property, String[]> getMetadataCommandArguments() {
        return this.metadataCommandArguments;
    }

    @Override // org.apache.tika.embedder.Embedder
    public Set<MediaType> getSupportedEmbedTypes(ParseContext parseContext) {
        return getSupportedEmbedTypes();
    }

    public boolean isQuoteAssignmentValues() {
        return this.quoteAssignmentValues;
    }

    public void setCommand(String... strArr) {
        this.command = strArr;
    }

    public void setCommandAppendOperator(String str) {
        this.commandAppendOperator = str;
    }

    public void setCommandAssignmentDelimeter(String str) {
        this.commandAssignmentDelimeter = str;
    }

    public void setCommandAssignmentOperator(String str) {
        this.commandAssignmentOperator = str;
    }

    public void setMetadataCommandArguments(Map<Property, String[]> map) {
        this.metadataCommandArguments = map;
    }

    public void setQuoteAssignmentValues(boolean z) {
        this.quoteAssignmentValues = z;
    }

    public void setSupportedEmbedTypes(Set<MediaType> set) {
        this.supportedEmbedTypes = Collections.unmodifiableSet(new HashSet(set));
    }

    public static boolean check(String[] strArr, int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{127};
        }
        try {
            int iWaitFor = (strArr.length == 1 ? Runtime.getRuntime().exec(strArr[0]) : Runtime.getRuntime().exec(strArr)).waitFor();
            for (int i : iArr) {
                if (iWaitFor == i) {
                    return false;
                }
            }
            return true;
        } catch (IOException | InterruptedException unused) {
            return false;
        }
    }

    public Set<MediaType> getSupportedEmbedTypes() {
        return this.supportedEmbedTypes;
    }
}
