import java.util.ArrayList;

public class BrowserHistory{

    private ArrayList<String> history = new ArrayList<>();

    public void addPage(String url) {
        history.add(url);
    }

    public String getLastPage() {
        if (history.size() > 1) {
            history.remove(history.size() - 1);
            return history.get(history.size() - 1);
        }
        return "No Previous Page";
    }
}