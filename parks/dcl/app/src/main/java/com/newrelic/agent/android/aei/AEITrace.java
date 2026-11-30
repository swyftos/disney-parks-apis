package com.newrelic.agent.android.aei;

import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils$$ExternalSyntheticBackport0;
import com.newrelic.agent.android.AgentConfiguration$$ExternalSyntheticBackport0;
import com.newrelic.agent.android.logging.AgentLogManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes6.dex */
public class AEITrace {
    static final Pattern TRACE_HEADER_REGEXP = Pattern.compile(".*----- pid (?<pid>.\\d+) at (?<timeCreated>\\d{4}-\\d{2}-\\d{2}[T ]{0,}[0-9:.-]+) -----(?<body>.*$)");
    static final Pattern TRACE_THREADS_REGEXP = Pattern.compile(".*DALVIK THREADS \\((?<threadCnt>\\d+)\\):\\s(.*)----- end (\\d+) -----", 8);
    static final Pattern TRACE_THREAD_ID_REGEXP = Pattern.compile("^\"(?<threadName>.*)\" (.*)prio=(\\d+).*$");
    String createTime;
    String pid;
    final ArrayList<String> threads;

    public AEITrace() {
        this.threads = new ArrayList<>();
    }

    public AEITrace(File file) {
        this();
    }

    public AEITrace(int i, File file) {
        this(file);
        this.pid = String.valueOf(i);
    }

    public AEITrace decomposeFromSystemTrace(String str) {
        String strReplace = AgentConfiguration$$ExternalSyntheticBackport0.m(str).replace('\n', '\t');
        Matcher matcher = TRACE_HEADER_REGEXP.matcher(strReplace);
        if (matcher.matches()) {
            String str2 = this.pid;
            if (str2 == null || SmackUtils$$ExternalSyntheticBackport0.m(str2)) {
                this.pid = matcher.group(1);
            }
            this.createTime = AgentConfiguration$$ExternalSyntheticBackport0.m(matcher.group(2));
        } else {
            AgentLogManager.getAgentLog().debug("The trace file does not contain the expected file header.");
        }
        Matcher matcher2 = TRACE_THREADS_REGEXP.matcher(strReplace);
        if (matcher2.matches()) {
            parseThreadsData(AgentConfiguration$$ExternalSyntheticBackport0.m(matcher2.group(2)));
            return this;
        }
        AgentLogManager.getAgentLog().error("The trace file does not contain the expected threads data.");
        return this;
    }

    private ArrayList<String> parseThreadsData(String str) {
        if (str != null && !str.isEmpty()) {
            this.threads.addAll(List.of((Object[]) str.split("\t\t")));
            this.threads.removeIf(new Predicate() { // from class: com.newrelic.agent.android.aei.AEITrace$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return AEITrace.$r8$lambda$2djTbzsKiZqcK4ud0IPS969lRDQ((String) obj);
                }
            });
            this.threads.replaceAll(new UnaryOperator() { // from class: com.newrelic.agent.android.aei.AEITrace$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AEITrace.$r8$lambda$Efk2WyRjogKfXrEg7X0LyygyM9E((String) obj);
                }
            });
        }
        return this.threads;
    }

    public static /* synthetic */ boolean $r8$lambda$2djTbzsKiZqcK4ud0IPS969lRDQ(String str) {
        return !TRACE_THREAD_ID_REGEXP.matcher(str).matches();
    }

    public static /* synthetic */ String $r8$lambda$Efk2WyRjogKfXrEg7X0LyygyM9E(String str) {
        return (String) Arrays.stream(str.split("\t")).filter(new Predicate() { // from class: com.newrelic.agent.android.aei.AEITrace$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AEITrace.$r8$lambda$Kxxm7BKyCgyTM36qBZhfOHrrTSw((String) obj);
            }
        }).collect(Collectors.joining("\n"));
    }

    public static /* synthetic */ boolean $r8$lambda$Kxxm7BKyCgyTM36qBZhfOHrrTSw(String str) {
        return !str.trim().matches("[(|-].*");
    }

    public ArrayList<String> getThreads() {
        return this.threads;
    }

    public String getPid() {
        return this.pid;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String toString() {
        return (String) this.threads.stream().collect(Collectors.joining("\n\n"));
    }
}
