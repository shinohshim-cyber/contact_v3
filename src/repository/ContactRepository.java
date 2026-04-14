package repository;

import state.ContactState;
import vo.Contact;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ContactRepository {
    private final ContactState state;

    public ContactRepository(ContactState state) {
        this.state = state;
    }

    public void save(Long id, Contact contact) {
        System.out.println("[ContactRepository.save()]");
        state.getStore().put(id, contact);
        state.increaseId();
        System.out.println("추가되었습니다.");
    }

    public Map<Long, Contact> findAll() {
        System.out.println("[ContactRepository.findAll()]");
        return state.getStore();
    }

    public boolean findById(Long deleteId) {
        System.out.println("[ContactRepository.findById()]");
        return state.getStore().containsKey(deleteId);
    }

    public Map<Long, Contact> search(String name) {
        Map<Long, Contact> searchResult = new HashMap<>();
        for (Long key : state.getStore().keySet()) {
            Contact contact = state.getStore().get(key);
            if (contact.getName().contains(name)) {
                searchResult.put(key, contact);
            }
        }
        return searchResult;
    }

    public void deleteById(Long deleteId) {
        System.out.println("[ContactRepository.deleteById()]");
        state.getStore().remove(deleteId);
    }

    public void updateById(Long updateId, String updatePhone) {
        System.out.println("[ContactRepository.updateById()]");
        //  1. 수정할 대상의 연락처를 찾아서
        //  그 안에 있는 전화번호를 수정한다.
        Contact contact = state.getStore().get(updateId);
        //  2. 해당 id에 다시 저장
        contact.setPhone(updatePhone);
        //  맵은 key가 같으면 수정이 된다.
        state.getStore().put(updateId, contact);
    }
}
