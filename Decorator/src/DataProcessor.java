//Component Interface
public interface DataProcessor {
    String process(String data);
}

//Concrete Component
class RawDataprocessor implements DataProcessor{

    @Override
    public String process(String data) {
        return data;
    }
}

//Base Decorator
abstract class DataProcessorDecorator implements DataProcessor{
    protected DataProcessor dataProcessor;
    public DataProcessorDecorator(DataProcessor dataProcessor){
        this.dataProcessor = dataProcessor;
    }

    @Override
    public String process(String data) {
        return dataProcessor.process(data);
    }
}

//Concrete Decorator
class MakingDecorator extends DataProcessorDecorator{
    public MakingDecorator(DataProcessor dataProcessor){
        super(dataProcessor);
    }

    @Override
    public String process(String data) {
        String processedData =super.process(data);
        return processedData.replaceAll("[0-9]","*");
    }
}

class Base64Decorator extends DataProcessorDecorator{
    public Base64Decorator(DataProcessor dataProcessor){
        super(dataProcessor);
    }

    @Override
    public String process(String data) {
        String processed =super.process(data);
        return java.util.Base64.getEncoder().encodeToString(processed.getBytes());
    }
}

class PrefixDecorator extends DataProcessorDecorator{
    public PrefixDecorator(DataProcessor dataProcessor){
        super(dataProcessor);
    }

    @Override
    public String process(String data) {
        String processed =super.process(data);
        return "[SECURE-LOG] " + processed;
    }
}


