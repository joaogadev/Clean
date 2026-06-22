package Services;

import Model.ItemLimpeza;

import java.util.ArrayList;
import java.util.List;

public class GetDirectorys {

    public List<ItemLimpeza> getInstalledProgramsWindows() {
        List<ItemLimpeza> lista = new ArrayList<>();
        try {
            //usando WMIC para permite gerenciar e consultar informações do Windows de forma avançada e automatizada.
            Process p = Runtime.getRuntime().exec(
                    "wmic product get name, version, installdate /format:csv"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
