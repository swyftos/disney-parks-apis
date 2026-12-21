package io.cucumber.stepexpression;

import gherkin.pickles.PickleStep;
import gherkin.pickles.PickleString;
import gherkin.pickles.PickleTable;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class ExpressionArgumentMatcher implements ArgumentMatcher {
    private final StepExpression expression;

    public ExpressionArgumentMatcher(StepExpression stepExpression) {
        this.expression = stepExpression;
    }

    @Override // io.cucumber.stepexpression.ArgumentMatcher
    public List<Argument> argumentsFrom(PickleStep pickleStep, Type... typeArr) {
        if (pickleStep.getArgument().isEmpty()) {
            return this.expression.match(pickleStep.getText(), typeArr);
        }
        gherkin.pickles.Argument argument = pickleStep.getArgument().get(0);
        if (argument instanceof PickleString) {
            return this.expression.match(pickleStep.getText(), ((PickleString) argument).getContent(), typeArr);
        }
        if (argument instanceof PickleTable) {
            return this.expression.match(pickleStep.getText(), PickleTableConverter.toTable((PickleTable) argument), typeArr);
        }
        throw new IllegalStateException("Argument was neither PickleString nor PickleTable");
    }
}
